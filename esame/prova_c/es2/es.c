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
    printf("\nrichieste: %d ", count);
    exit(12);
}

int main(int argc, char **argv)
{
    int fd, pid1, pid2, pid3, p1p2[2], p2p3[2], n;
    char matricola[20], data[5], path[100], str[10];
    DIR *dir;

    if(argc != 2)
    {
        printf("errore numero argomenti\n");
        exit(1);
    }

    if(argv[1][0] == '/')
    {
        printf("errore percorso non relativo\n");
        exit(2);
    }

    dir = opendir(argv[1]);
    if(dir == NULL)
    {
        printf("errore dir inesistente\n");
        exit(3);
    }

    signal(SIGINT, handler_sigint);

    while (1)
    {
        printf("inserire matricola: ");
        scanf("%s", matricola);

        printf("inserire data: ");
        scanf("%s", data);

        printf("inserire numero di risultati: ");
        scanf("%d", &n);

        sprintf(path, "%s/%s.log", argv[1], data);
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

            execlp("grep", "grep", matricola, path, (char *)0);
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

            execlp("sort", "sort", "-t", ",", "-n", (char *)0);
            printf("errore execlp sort");
            exit(9);
        }

        close(p1p2[0]);
        close(p1p2[1]);

        pid3 = fork();
        if(pid3 < 0)
        {
            printf("errore fork p3\n");
            exit(10);
        }
        if(pid3 == 0)
        {
            signal(SIGINT, SIG_DFL);
            close(p2p3[1]);
            close(0);
            dup(p2p3[0]);
            close(p2p3[0]);
            close(1);

            open("presenze.txt", O_WRONLY | O_CREAT | O_TRUNC, 0666);
            sprintf(str, "%d", n);
            execlp("tail", "tail", "-n", str, (char *)0);
            printf("errore execlp tail\n");
            exit(11);
        }

        close(p2p3[0]);
        close(p2p3[1]);

        wait(NULL);
        wait(NULL);
        wait(NULL);
        count++;
    }
}