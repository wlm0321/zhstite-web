function clear(){
	odin.reset();
}
function compute(){}
function query(){}
  	////////////控制日期格式////////////
 function time(){
	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}

var aac007,aac001;
function getPersonInfo(record){
    aac001=record.aac001;
	aac007=record.aac007;
	document.all.aac003_1.value=record.aac003;
	document.all.aac001_1.value=aac001;
	document.all.eac001_1.value=record.eac001;
	document.all.aae135_1.value=record.aae135;
	findAc02Info(aac001,findAc02InfoSuccess,findFail);
}

function findAc02InfoSuccess(response){
	if(response.data!=null){
		document.all.aac033.value=response.data.aac033;
		document.all.aaz159.value=response.data.aaz159;
		document.all.aaz157.value=response.data.aaz157;
		document.all.aae206.value=response.data.aae206;
		document.all.aae030c.value=response.data.aae030c.toString().substring(0,6);
		document.all.aae030j.value=response.data.aae030j.toString().substring(0,6);
	}else{
		alert("该人员没有企业或事业养老");
		odin.reset();
	}

}

function findFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
}

function alerttime(){
	var aac001_1=document.all.aac001_1.value;
	if(aac001_1!=null&&aac001_1!=""){
		var aac033=document.all.aac033.value;
		var aae206=document.all.aae206.value;
		var aae030c=document.all.aae030c.value;
		var aae030j=document.all.aae030j.value;
		aac033=aac033.replace(/\s|\-/g, "");
		aae206=aae206.replace(/\s|\-/g, "");
		aae030c=aae030c.replace(/\s|\-/g, "");
		aae030j=aae030j.replace(/\s|\-/g, "");
		var systime=SysParam.opym;
		var systdate=SysParam.sysdate.format('Ymd');
		if(aac033!=0&&aac033!=null&&aac033!=""){
			if(aac033<aac007){
				alert("养老首次参保日期不能小于参加工作时间");
				document.all.aac033.value=aac007;
			}else if(aac033>systdate){
				alert("养老首次参保日期不能大于当前系统时间");
				document.all.aac033.value=systdate;
			}
		}
		if(aae206!=0&&aae206!=null&&aae206!=""){
			if(aae206>systime){
				alert("养老账户建立年月不能大于当前业务年月");
				document.all.aae206.value=systime;
			}
			
			if(aac033!=0&&aac033!=null&&aac033!=""){
				aac033=aac033.toString().substring(0,6);
				if(aae206<aac033){
					alert("养老账户建立年月不能小于于养老首次参保日期");
					document.all.aae206.value=aac033;
				}
			}
		}
		if(aae030c!=0&&aae030c!=null&&aae030c!=""){
			if(aae030c>systime){
				alert("养老参保年月不能大于当前业务年月");
				document.all.aae030c.value=systime;
			}
			if(aac033!=0&&aac033!=null&&aac033!=""){
				aac033=aac033.toString().substring(0,6);
				if(aae030c<aac033){
					alert("养老参保年月不能小于于养老首次参保日期");
					document.all.aae030c.value=aac033;
				}
			}
		}
		if(aae030j!=0&&aae030j!=null&&aae030j!=""){
			if(aae030j>systime){
				alert("养老缴费年月不能大于当前业务年月");
				document.all.aae030j.value=systime;
			}
			if(aac033!=0&&aac033!=null&&aac033!=""){
				aac033=aac033.toString().substring(0,6);
				if(aae030j<aac033){
					alert("养老缴费年月不能小于于养老首次参保日期");
					document.all.aae030j.value=aac033;
				}
			}
		}
	}else{
		alert("请先输入人员！");
		odin.reset();
	}
	
}

function save(){
	odin.submit(document.insureAlertTime_wanghForm,saveSuccess,findFail);
}

function saveSuccess(){
	odin.confirm("保存成功,是否跳到补缴页面",doOther,"提示");
}

 function doOther(btn)
    {   
    	if(btn=="ok"){
    		var tabs=top.main.tabs;
			var aid="8D6FB572750800D3CC6DA51ACDF53042"; //模块编码，非子系统编码 	   
			var tab=tabs.getItem(aid);
			if (tab){tabs.remove(tab);}
    		odin.loadPageInTab("8D6FB572750800D3CC6DA51ACDF53042","/pages/fundcollection/specialrepayable/OpenSpecialrepayableAction.do?aac001="+aac001+"",true,"");
    				
    		odin.reset();
	
    	}else{
    	    odin.reset();
    	}
    } 

