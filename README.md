Created a CRUD based Application , which performs following operation
1: Get Blog post by Id
2: Get All Blog post
3: Update Post by Request body and Id
4: Delete Post by id
5: Post Blog 
6: Get all Blog post which contain specific keyword

Added Specific Status code for each operations
Implemented JPQA query for Getting all post for specific keyword
Have a different table for input field which contains arrays.--> done using @ElementCollection and @CollectionTable(name ="Table",JoinColumns= @JoinColumn(name="id"))
Handled creation data and update date timming using @CreationTimestamp  and @UpdateTimestamp

https://roadmap.sh/projects/blogging-platform-api
