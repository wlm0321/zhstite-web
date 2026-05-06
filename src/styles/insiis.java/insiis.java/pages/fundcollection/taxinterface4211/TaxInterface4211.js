function clear(){}

function save1(){
	var dsqybm = document.all.dsqybm.value;
	var aae030 = document.all.aae030.value;
	var aae031 = document.all.aae031.value;
	if(dsqybm==null || dsqybm==""){
		alert(" 没有输入单位或个人则表示取全部未取到数据!");
		//return false;
	}
	if(aae030==null || aae030==""){
		alert(" 开始时间不允许为空!");
		return false;
	}
	if(aae031==null || aae031==""){
		alert(" 结束时间不允许为空!");
		return false;
	}
	send4211(dsqybm,aae030,aae031,send4211succ,null);
}

function send4211succ(response){
	var dsqybm = document.all.dsqybm.value;
	alert(dsqybm);
	save(dsqybm);
}

function saveSucc(response){
	alert("到账完成，请查看到账结果！");
}

function compute(){}

function query(){
	var dsqybm = document.all.dsqybm.value;
	var aae030 = document.all.aae030.value;
	var aae031 = document.all.aae031.value;
	if(dsqybm==null || dsqybm==""){
		alert(" 没有输入单位或个人则表示查询全部未取到数据!");
		//return false;
	}
	if(aae030==null || aae030==""){
		alert(" 开始时间不允许为空!");
		return false;
	}
	if(aae031==null || aae031==""){
		alert(" 结束时间不允许为空!");
		return false;
	}
    odin.loadPageGridWithQueryParams("grid",{dsqybm:dsqybm,aae030:aae030,aae031:aae031});

}




    //////////////////////获取人员信息///////////////////////////
    function getPersonInfo(response){
    	document.all.aac001.value=response.aac001;
    	getDsqybm(response.aac001,'1',getDsqybmSucc, null);
    }
    
    function orgSearch(){
    	var aaz001 = document.all.aaz001.value;
    	//alert(aaz001);
    	getDsqybm(aaz001,'2',getDsqybmSucc, null);
    }
    
    function getDsqybmSucc(response){
    	document.all.dsqybm.value = response.data;
    }

