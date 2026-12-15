#include <stdlib.h>
#include <string.h>
#include <signal.h>
#include <fcntl.h>
#include <dirent.h>
#include <unistd.h>
#include <sys/wait.h>
#include <stdio.h>

static volatile sig_atomic_t count = 0;

void handler_sigint(int sig)
{
    printf("richieste completate: %d\n", count);
    exit(0);
}


int main(int argc, char **argv)
{
    int pid1, pid2, pid3, p1p2[2], p2p3[2], p3p0[2], n, fd;
    char filiale[20], data[9], path[100], buf;

    if (argc != 2)
    {
        printf("errore: numero sbagliato di argomenti\n");
        exit(1);
    }

    if (argv[1][0] != '/')     
    {
        printf("errore: il percorso deve essere assoluto\n");
        exit(2);
    }

    if (opendir(argv[1]) == NULL)
    {
        printf("errore: path non esistente\n");
        exit(3);
    }

    signal(SIGINT, handler_sigint);

    while (1)
    {
        printf("inserire filiale: ");
        scanf("%s", filiale);

        printf("inserire data (YYYYMMDD): ");
        scanf("%s", data);

        printf("inserire numero di prenotazioni da visualizzare: ");
        scanf("%d", &n);


        sprintf(path, "%s/%s.book", argv[1], filiale);
        fd = open(path, O_RDONLY);
        if (fd < 0){
            printf("errore: il file %s non esiste\n", path);
            continue;
        }
        close(fd);


        if(pipe(p1p2) < 0)
        {
            printf("errore pipe p1p2\n");
            exit(2);
        }
        pid1 = fork();
        if(pid1 < 0)
        {
            printf("errore fork p1");
            exit(3);
        }
        if(pid1 == 0)
        {
            signal(SIGINT, SIG_DFL);

            close(p1p2[0]);
            close(1);
            dup(p1p2[1]);
            close(p1p2[1]);

            execlp("grep", "grep", data, path, (char *)0);
            printf("errore execlp grep\n");
            exit(8);
        }


        if(pipe(p2p3) < 0)
        {
            printf("errore pipe p2p3\n");
            exit(4);
        }
        pid2 = fork();
        if(pid2 < 0)
        {
            printf("errore fork p2");
            exit(5);
        }
        if(pid2 == 0)
        {
            signal(SIGINT, SIG_DFL);

            close(p1p2[1]);
            close(p2p3[0]);

            close(0);
            dup(p1p2[0]);
            close(p1p2[0]);

            close(1);
            dup(p2p3[1]);
            close(p2p3[1]);

            execlp("sort", "sort", "-n", NULL);
            printf("errore execlp sort\n");
            exit(8);
        }


        close(p1p2[0]);
        close(p1p2[1]);


        if(pipe(p3p0) < 0)
        {
            printf("errore pipe p3p0\n");
            exit(6);
        }
        pid3 = fork();
        if(pid3 < 0)
        {
            printf("errore fork p3");
            exit(7);
        }
        if(pid3 == 0)
        {
            char str[10];
            signal(SIGINT, SIG_DFL);

            close(p2p3[1]);
            close(0);
            dup(p2p3[0]);
            close(p2p3[0]);

            close(p3p0[0]);
            close(1);
            dup(p3p0[1]);
            close(p3p0[1]);

            sprintf(str, "%d", n);
            execlp("head", "head", "-n", str, NULL);
            printf("errore execlp head");
            exit(9);
        }

        close(p2p3[0]);
        close(p2p3[1]);

        close(p3p0[1]);

        while(read(p3p0[0], &buf, 1) > 0)
        {
            write(1, &buf, 1);
        }

        close(p3p0[0]);

        wait(NULL);
        wait(NULL);
        wait(NULL);
        count++;
    }
}