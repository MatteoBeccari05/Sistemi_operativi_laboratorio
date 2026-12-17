#include <stdio.h> 
#include <stdlib.h> 
#include <string.h> 
#include <unistd.h> 
#include <fcntl.h>
#include <signal.h> 
#include <dirent.h> 
#include <sys/wait.h>

static volatile sig_atomic_t count = 0;

void handler_sigint(int s)
{
    printf("\nrichieste: %d \n", count);
    exit(0);
}

int main(int argc, char **argv)
{
    int n, fd, pid1, pid2, pid3, p1p2[2], p2p3[2], p3p0[2], nread;
    char citta[30], data[9], path[100], str_n[10], buff[1024];
    DIR *dir;

    if(argc != 2)
    {
        printf("errore numero argomenti\n");
        exit(1);
    }

    if(argv[1][0] != '/')
    {
        printf("errore path non assoluto\n");
        exit(2);
    }

    dir = opendir(argv[1]);
    if(dir == NULL)
    {
        printf("dir inesistente\n");
        exit(3);
    }
    closedir(dir);

    signal(SIGINT, handler_sigint);

    while(1)
    {
        printf("inserire citta: ");
        scanf("%s", citta);

        printf("inserire data: ");
        scanf("%s", data);

        printf("inserire numero di risultati: ");
        scanf("%d", &n);

        sprintf(path, "%s/%s.book", argv[1], citta);
        fd = open(path, O_RDONLY);
        if(fd < 0)
        {
            printf("file inesistente\n");
            continue;
        }
        close(fd);

        if(pipe(p1p2) < 0)
        {
            printf("errore pipe p1p2\n");
            exit(4);
        }
        pid1 = fork();
        if(pid1 < 0)
        {
            printf("errore fork p1");
            exit(5);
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
            exit(6);
        }

        if(pipe(p2p3) < 0)
        {
            printf("errore pipe p2p3\n");
            exit(7);
        }
        pid2 = fork();
        if(pid2 < 0)
        {
            printf("errore fork p2");
            exit(8);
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

            execlp("sort", "sort", "-n", (char *)0);
            printf("errore execlp sort\n");
            exit(9);
        }

        close(p1p2[0]);
        close(p1p2[1]);

        if(pipe(p3p0) < 0)
        {
            printf("errore pipe p3p0\n");
            exit(10);
        }
        pid3 = fork();
        if(pid3 < 0)
        {
            printf("errore fork p3");
            exit(11);
        }
        if(pid3 == 0)
        {
            signal(SIGINT, SIG_DFL);
            close(p2p3[1]);
            close(0);
            dup(p2p3[0]);
            close(p2p3[0]);
            close(p3p0[0]);
            close(1);
            dup(p3p0[1]);
            close(p3p0[1]);

            sprintf(str_n, "%d", n);
            execlp("head", "head", "-n", str_n, (char *)0);
            printf("errore execlp head\n");
            exit(12);
        }

        close(p2p3[0]);
        close(p2p3[1]);
        close(p3p0[1]);

        while((nread = read(p3p0[0], buff, sizeof(buff))) > 0)
        {
            write(1, buff, nread);
        }
        close(p3p0[0]);

        wait(NULL);
        wait(NULL);
        wait(NULL);
        count++;
    }
}