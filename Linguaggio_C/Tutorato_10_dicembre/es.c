#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <dirent.h>
#include <signal.h>
#include <sys/wait.h>
#include <sys/types.h>

static volatile sig_atomic_t count = 0;

void handler_sigint(int s)
{
    printf("\nRichieste servite: %d\n", count);
    exit(-1);
}

int main(int argc, char **argv)
{
    int pid1, pid2, pid3;
    int p1p2[2], p2p3[2], p3p0[2];
    char giorno[16], sala[64];
    char path[256];
    char buffer[1024];
    int fd, nread;
    DIR *dir;

    if(argc != 2)
    {
        printf("numero argomenti sbagliato\n");
        exit(0);
    }

    if(argv[1][0] == '/')
    {
        printf("percorso non relativo\n");
        exit(1);
    }

    if((dir = opendir(argv[1])) == NULL)
    {
        printf("percorso inesistente\n");
        exit(2);
    }
    closedir(dir);

    signal(SIGINT, handler_sigint);

    while(1)
    {
        printf("Inserire giorno: ");
        scanf("%s", giorno);

        printf("Inserire sala: ");
        scanf("%s", sala);

        sprintf(path, "%s/%s.spt", argv[1], giorno);

        if((fd = open(path, O_RDONLY)) < 0)
        {
            printf("file inesistente\n");
            continue;
        }
        close(fd);

        if(pipe(p1p2) < 0)
        {
            printf("errore creazione pipe\n");
            exit(3);
        }
        pid1 = fork();
        if(pid1 < 0)
        {
            printf("errore fork p1\n");
            exit(4);
        }
        if(pid1 == 0)
        {
            signal(SIGINT, SIG_DFL);

            close(p1p2[0]);
            close(1);
            dup(p1p2[1]);
            close(p1p2[1]);

            execlp("grep", "grep", sala, path, (char *)0);
            printf("errore execlp grep\n");
            exit(5);
        }

        if(pipe(p2p3) < 0)
        {
            printf("errore pipe p2p3\n");
            exit(6);
        }
        pid2 = fork();
        if(pid2 < 0)
        {
            printf("errore fork p2\n");
            exit(7);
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
            exit(8);
        }

        close(p1p2[0]);
        close(p1p2[1]);

        if(pipe(p3p0) < 0)
        {
            printf("errore pipe p3p0\n");
            exit(9);
        }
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
            close(p3p0[0]);
            close(0);
            dup(p2p3[0]);
            close(p2p3[0]);

            close(1);
            dup(p3p0[1]);
            close(p3p0[1]);

            execlp("cut", "cut", "-d,", "-f1,2,3", (char *)0);
            printf("errore execlp cut\n");
            exit(11);
        }

        close(p2p3[0]);
        close(p2p3[1]);
        close(p3p0[1]);

        while((nread = read(p3p0[0], buffer, sizeof(buffer) - 1)) > 0)
        {
            buffer[nread] = '\0';
            printf("%s", buffer);
        }

        close(p3p0[0]);

        wait(NULL);
        wait(NULL);
        wait(NULL);

        count++;
    }
}