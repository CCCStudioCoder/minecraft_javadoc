While almost all Java projects have a clear javadoc, one of the
that everyone knows, doesn't: Minecraft.

It seems that Mojang is not going to make Java modding easy, and for him,
obfuscation maps are enough for them.

But together we can create a futuristic Minecraft, where modding is
so easy that it becomes part of the game.

<h3>It's the entire aim of this project</h3>
<b>Make Minecraft great again!</b>

<h2>How can you help use?<h2/>
This project is very simple, it contains only two folders:
<ul>
    <li><code>app</code>: the source code of the program to combine
    the Minecraft's code.</li>
    <li><code>javadoc</code>: the javadoc to combine.</li>
</ul>

The essential work is the javadoc folder.

<h3>Preparing your environment</h3>
You'll need a GitHub account to fork this repository and then
clone it on your computer. <br/>
<pre>
git init <br>
git clone https://github.com/CCCStudioCoder/minecraft_javadoc.git
</pre>

<h3>Adding javadoc</h3>
To add javadoc to a particular class, you'll need to create a file with the same name as the class,
but end with a <code>.txt</code> extension.
This file must also follow the same path.

<h4>Syntax</h4>
Each file is a list of instructions.
The syntax of an instruction is always the same:
<pre>
pointer {
/**
 * Javadoc
 */
}
</pre>
<code>Javadoc</code> is the javadoc, and <code>pointer<code/> "point" on what the javadoc explains.
Pointers can be:
<ul>
<li><code>class</code> for the javadoc on the class itself. Use it also for "package-info.java" classes.</li>
<li><code>type name</code> for variables.</li>
<li><code>type name(Param1 name1, ...)</code> for functions. You are not required to provide a name.</li>
</ul>