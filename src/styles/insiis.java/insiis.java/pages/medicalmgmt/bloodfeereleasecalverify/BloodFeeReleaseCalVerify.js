
function clear(){
	odin.reset();
}

function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;
//    if(aac001!=''&&aac001!=null){
//    	 document.all.eke054.value='';
//    	 document.all.eke054.disabled=true;
//    	 document.all.aaa121.value='';
//    	 document.all.aaa121.disabled=true;
//    	 document.all.aae036bg.value='';
//    	 document.all.aae036bg.disabled=true;
//    	 document.all.aae036ed.value='';
//    	 document.all.aae036ed.disabled=true;
//    	 document.all.aae016.value='';
//    	 document.all.aae016.disabled=true;
//    } else {
//    	 document.all.eke054.disabled=false;
//		 document.all.aaa121.disabled=false;
//		 document.all.aae036bg.disabled=false;
//		 document.all.aae036ed.disabled=false;
//		 document.all.aae016.disabled=false;
//    }
    query();
}

 function query(){
	var sql="select nvl(k.aae016,'0') aae016,eke054,a.aac001,aaz001,eac001,aac003,eke083,eke084,b.aaa121," +
			" s.operatorname aae011,to_char(k.aae036,'yyyy-mm-dd') aae036,y.operatorname aae014," +
			" to_char(k.aae015,'yyyy-mm-dd') aae015,k.aaz308,k.aae013 " +
			" from kcic k,ac01 a,ae02 b,sysuser s,sysuser y " +
			" where a.aac001(+)=k.aac001 and k.aaz002=b.aaz002 and s.username=k.aae011 " +
			" and y.username(+)=k.aae014 and b.aaa121 in ('K10016','K10017')";
	var aac001=document.all.aac001.value;
	if(aac001!=''&&aac001!=null){
		sql += " and k.aac001="+aac001;
	}
	var eke054=document.all.eke054.value;
	if(eke054!=''&&eke054!=null){
		sql += " and k.eke054="+eke054;
	}
	var aaa121=document.all.aaa121.value;
	if(aaa121!=''&&aaa121!=null){
		sql +=  " and b.aaa121='"+aaa121+"' ";
	}
	var aae016=document.all.aae016.value;
	if(aae016!=''&&aae016!=null){
		sql += " and nvl(k.aae016,'0')='"+aae016+"'";
	}
	var aae036bg=document.all.aae036bg.value.replace(/\s|\-/g, "");
	if(aae036bg!=''&&aae036bg!=null){
		sql += " and to_char(k.aae036,'yyyymmdd')>="+aae036bg;
	}
	var aae036ed=document.all.aae036ed.value.replace(/\s|\-/g, "");
	if(aae036ed!=''&&aae036ed!=null){
		sql += " and to_char(k.aae036,'yyyymmdd')<="+aae036ed;
	}
	var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('kcic', params);
}
//审核通过
function auditpass(){
	document.all.flag.value="1";
	document.all.audittype.value="审核通过";
	validate();
}
//审核不通过
function auditnopass(){
	document.all.flag.value="2";
	document.all.audittype.value="审核不通过";
	validate();
}

//验证
//audittype用于日志记录中的详细信息
function validate(){
	var data=Ext.getCmp("kcic").store.data;
	var num=0;
	for(var i=0;i<data.length;i++){
		if(data.itemAt(i).get('check')){
			num += 1;
		}
	}
	if (num>0){
		var audittype=document.all.audittype.value;
		document.all.audittype.value = num+"条记录，"+audittype;
		odin.getCheckGridToJsonData('kcic');
		odin.submit(document.all.BloodFeeReleasecalVerifyForm,savesuccess,null);
	}
	else{
		alert("请勾选记录再进行审核操作！");
		return false;
	}
}

function savesuccess(response){
	var flag=document.all.flag.value;
	if(flag=="1"){
		alert("审核通过成功");
	}
	else{
		alert("审核不通过成功");
	}
    reset();
    query();
}
function reset(){
	document.all.eke054.value = "";
	odin.setSelectValue('aaa121',"");
	odin.setSelectValue("aae016","0");
	var date=SysParam.sysdate;
	document.all.aae036bg.value=date.format('Y-m-d');
	document.all.aae036ed.value=date.format('Y-m-d');
	document.all.audittype.value="";
}

function startDate(obj){
		var start1=document.all.aae036bg.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036bg.value="";
       	}
		var start=document.all.aae036bg.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");
			document.all.aae036bg.value=sysdate;
			}
		var startDate=document.all.aae036bg.value; 		
		}
		
	function endDate(obj){
		var start1=document.all.aae036ed.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036ed.value="";
       	}
		var startTime=document.all.aae036bg.value;
		var end=document.all.aae036ed.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			odin.alert("不能大于当前日期!");
			document.all.aae036ed.value=systime;
			}
		if((end!="")&&(startTime>end)){
			odin.alert("终止时间不能小于开始时间!");
			document.all.aae036ed.value="";
			}
		var endDate=document.all.aae036ed.value;
		}



