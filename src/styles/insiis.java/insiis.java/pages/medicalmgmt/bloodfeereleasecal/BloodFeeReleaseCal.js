/**
 * 追款为负数，付款为正数
 */
function clear(){
	odin.reset();
}

function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;
    document.all.aae135.value=response.aae135;
    query();
    getCardInfo(aac001,getCardInfoSuccess,null);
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
//	var eke054=document.all.eke054.value;
//	if(eke054!=''&&eke054!=null){
//		sql += " and k.eke054="+eke054;
//	}
	var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('kcicgrid', params);
}

function getCardInfoSuccess(response){
		if (response.data.kc54.length>0) {
			odin.setSelectValue("eaz050",response.data.kc54[0].eaz050);
			document.all.eaz049.value=response.data.kc54[0].eaz049;
			odin.setSelectValue("aae008",response.data.kc54[0].aae008);
			var aae009=response.data.kc54[0].aae009;
			if(aae009!=""){
				document.all.aae009.value=aae009;
			} else {
				document.all.aae009.value=response.data.kc54[0].eac014;
			}
			document.all.aae010.value=response.data.kc54[0].aae010;
		} else {
			document.all.eaz049.value="";
			document.all.aae008.value="";
			document.all.aae009.value="";
			document.all.aae010.value="";
		}
	}

function save(){
	if(document.all.eke083.value != null && document.all.eke083.value != "" 
			&& document.all.eke083.value != 0.0){
		odin.submit(document.all.BloodFeeReleasecalForm,savesuccess,null);
	}
	else {
			alert("发放金额不能为0或空");
	}
}

function savesuccess(response){
	alert("保存成功");
    odin.reset();
}
function reset(){
	document.all.eke054.value = "";
	document.all.eke083.value = "";
	odin.setSelectValue('eke084',"");
}



