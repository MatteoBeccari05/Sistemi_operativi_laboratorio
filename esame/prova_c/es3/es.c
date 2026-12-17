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
    printf("\nrichieste: %d", count);
    exit(0);
}

void handler_sigusr1(int s){}

int main(int argc, char **argv)
{
    int fd, pid1, pid2, pid3, p1p2[2], p2p3[2];
    char edificio[20], data[5], path[100];
    DIR *dir;

    if(argc != 2)
    {
        printf("numero argomenti errato\n");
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
        printf("dir non esistente\n");
        exit(3);
    }
    closedir(dir);

    signal(SIGINT, handler_sigint);

    while(1)
    {
        printf("Inserire edificio: ");
        scanf("%s", edificio);

        printf("inserire data: ");
        scanf("%s", data);

        sprintf(path, "%s/%s.eng", argv[1], data);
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
            printf("errore fork p1\n");
            exit(5);
        }
        if(pid1 == 0)
        {
            signal(SIGINT, SIG_DFL);
            signal(SIGUSR1, handler_sigusr1);
            pause();
            close(p1p2[0]);
            close(1);
            dup(p1p2[1]);
            close(p1p2[1]);

            execlp("grep", "grep", edificio, path, (char *)0);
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
            printf("errore fork p2\n");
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

            execlp("sort", "sort", "-t", ",", "-n", "-r", (char *)0);
            printf("errore execlp sort\n");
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

            execlp("cut", "cut", "-d,","-f1,2", (char *)0);
            printf("errore execlp cut\n");
            exit(11);
        }

        close(p2p3[0]);
        close(p2p3[1]);

        sleep(1);
        kill(pid1, SIGUSR1);
        wait(NULL);
        wait(NULL);
        wait(NULL);
        count++;
    }
}