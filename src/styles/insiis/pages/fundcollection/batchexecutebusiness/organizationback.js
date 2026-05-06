
function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
     	return false;
    }
}

function getSucc(){

}

function clear(){}

function compute(){}

function save(){}

function query(){}

function rollback(){
	var aaz001 = document.all.aaz001.value;
	var aae002 = document.all.aae002.value;
	var eaz083 = document.all.eaz083.value;
	rollbackunit(aaz001,aae002,eaz083,backSucc,null);
}

function backSucc(){
	alert("回退成功");
}

function execute(){
	var aaz001 = document.all.aaz001.value;
	var aae002 = document.all.aae002.value;
	var eaz083 = document.all.eaz083.value;
	execute_org(aaz001,aae002,eaz083,executeSucc,null);
}

function executeSucc(){
	alert("执行成功");
}

function send(){
	var aae002 = document.all.aae002.value;
	var aaz001 = document.all.aaz001.value;
	var eaz083 = document.all.eaz083.value;
	sendfinance(aae002,aaz001,eaz083,sendSucc,null);
}

function sendSucc(){
	alert("发送财务成功");
}

function backfinance(){
	var aaz001 = document.all.aaz001.value;
	var aae002 = document.all.aae002.value;
	backsinglefinance(aaz001,aae002,backfinanceSucc,null);
}

function backfinanceSucc(){
	alert("回退财务成功");
}

