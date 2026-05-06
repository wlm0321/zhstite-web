function query(){

if(document.all.ake010_1.value==""){
	 alert("start");
	  	       return false;   
}
if(document.all.ake010_2.value==""){
	 alert("last");
	  	       return false;   
}
if(document.all.aac001.value==""){
	 alert("bianma");
	  	       return false;   
}
var starttime=document.all.ake010_1.value;
var lasttime=document.all.ake010_2.value;
var aac001=document.all.aac001.value;
 	var sql="select * from ac01 a,kc25 b,kc29 c where a.aac001=b.aac001 and b.aaz217=c.aaz217"+
			"and a.aac001="+aac001+ "and b.ake010>="+starttime+"and b.ake010<="+lasttime+";"
	var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}




function save(){
	 odin.submit(document.all.HealthCareSettlementForm,doSuccess,null);  
}
function doSuccess(){
	alert("success");
}

