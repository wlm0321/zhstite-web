function sele(){
var aac001=document.all.aac001.value;
var aaz001=document.all.aaz001.value;
var begin =document.all.begin.value;
var end=document.all.end.value;
var modname=document.all.modname.value;
var aae011=document.all.aae011.value;
var username=document.all.username.value;
var describe=document.all.describe.value;
sql1="select ac01.aae135,ac01.aac003,(select aab001 from ab01 where aaz001=gg10.aaz001) aab001, "+
"(select aab004 from ae10 where aaz001=gg10.aaz001) aab004, aae011, aae036, describe, modname, "+
"username, functionid from gg10 gg10,ac01 ac01 where gg10.aac001=ac01.aac001(+) ";
 
if(aac001)
sql1=sql1+" and gg10.aac001='"+aac001+"'";
if(aaz001)
sql1=sql1+" and gg10.aaz001='"+aaz001+"'";
if(modname)
sql1=sql1+" and gg10.modname like '%"+modname+"%'";
if(describe)
sql1=sql1+" and gg10.describe like '%"+describe+"%'";
if(aae011)
sql1=sql1+" and gg10.aae011='"+aae011+"'";
if(username)
sql1=sql1+" and gg10.username  like '%"+username+"%'";
if(begin)
sql1=sql1+" and to_char(gg10.aae036,'yyyymmdd')>='"+begin+"'";
if(end)
sql1=sql1+" and to_char(gg10.aae036,'yyyymmdd')<='"+end+"'";
//odin.alert(sql1);
//querySQL=sql1;

odin.loadPageGridWithQueryParams("list1",{querySQL:sql1,sqlType:"SQL"});
}
function doSelect(record){
	document.all.aac001.value=record.aac001;
	sele();
}
function getOrgInfo(record){
	document.all.aaz001.value=record.data.aaz001;
	sele();
}
function query(){
}

