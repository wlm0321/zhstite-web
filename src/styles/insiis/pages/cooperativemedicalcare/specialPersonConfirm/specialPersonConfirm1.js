function query(){
	var lx = document.all.lx.value;
	if(lx == null || lx == ''){
		alert("请选择人员类型");
		return false;
	}
	var jfnd = document.all.jfnd.value;
	var eac130 = document.all.eac130.value;
	var eac131 = document.all.eac131.value;
	getPersonInfo(jfnd,lx,eac130,eac131,getPersonInfoSuccess,getPersonInfoFail)
}

function getPersonInfoSuccess(response){
	var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			gridData[i] = new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.aac001=response.data[i].aac001;
  			gridData[i].data.eac130=response.data[i].eac130;
  			gridData[i].data.eac131=response.data[i].eac131;
  			gridData[i].data.eac001=response.data[i].eac001;
  			gridData[i].data.aac003=response.data[i].aac003;
  			gridData[i].data.aac004=response.data[i].aac004;
  			gridData[i].data.aae135=response.data[i].aae135;
  			gridData[i].data.eac133=response.data[i].eac133;
  			gridData[i].data.eac1332=response.data[i].eac1332;
  			gridData[i].data.eac134=response.data[i].eac134;
  			gridData[i].data.eac1342=response.data[i].eac1342;
  			gridData[i].data.eac135=response.data[i].eac135;
  			gridData[i].data.eac1352=response.data[i].eac1352;
  			gridData[i].data.eac166=response.data[i].eac166;
  			gridData[i].data.eac1662=response.data[i].eac1662;
  			
  			gridData[i].data.aae140=response.data[i].aae140;
            gridData[i].data.eac1343=' ';
  		}  		
  		gridStore.removeAll();
  		gridStore.add(gridData);
}

function getPersonInfoFail(response){
	
}

function clear(){
	odin.reset();
}

function compute(){
	
}

function save(){
//	alert("aaaa");
	odin.getGridJsonData("grid");
	odin.submit(document.specialpersonconfirmform,saveSuccess,null);
}

function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function doQuery(){
	
}

function setEac131(){
	var eac130=document.all.eac130.value;
	odin.loadDataForSelectStore('eac131','EAC131',eac130,null,true);
}

function expPersonInfo(){
	var jfnd = document.all.jfnd.value;
	var lx = document.all.lx.value;
	var eac130 = document.all.eac130.value;
	var eac131 = document.all.eac131.value;
	fileNameSim="居民医保残疾人人员比对";
    sheetNameSim="表1";
     	if(jfnd!=null && jfnd!='' && lx!=null && lx!=''){
			var sql = "";
			if(lx=="05"){
			sql = sql + " select eac130 镇街道,eac131 村社区,eac001 社保编码,aac003 姓名,aac004 性别,aae135 身份证,eac134 居民医保系统的标志,cjr 残联提供的数据"
	          + " from ("
	               + " select a.aac001,(select aaa103 from aa10 where aaa100='EAC130' and aaa102=b.eac130) eac130,"
	                      + " (select aaa103 from aa10 where aaa100='EAC131' and aaa102=b.eac131) eac131,"
	                      + " a.eac001,"
	                      + " a.aac003,"
	                      + " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004,"
	                      + " a.aae135,"
	                      + " (select aaa103 from aa10 where aaa100='EAC134' and aaa102=b.eac134) eac134,"
	                      + " decode(c.aac001,null,'无','残疾人') cjr"
	               + " from ac01 a,acn2 b left join acp1 c on c.aac001=b.aac001"
	               + " where a.aac001=b.aac001"
	                     + " and b.eac134='02'"
						 + " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)"
						 + " and a.aac001!= 3011687800 "  //该人员没有在系统的死亡信息，但已经死亡的
						+ " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)"
						+ "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='"+jfnd+"' and bbb.eac181='05' and bbb.eac182='1')"; 
			if(eac130 != null && eac130!=""){
				sql = sql + " and b.eac130='"+eac130+"'"; 
			}
			if(eac131 != null && eac131!=""){
				sql = sql + " and b.eac131='"+eac131+"'"; 
			}
			sql = sql + " union all"
	          + " select a.aac001,(select aaa103 from aa10 where aaa100='EAC130' and aaa102=b.eac130) eac130,"
	                 + " (select aaa103 from aa10 where aaa100='EAC131' and aaa102=b.eac131) eac131,"
	                 + " a.eac001,"
	                 + " a.aac003,"
	                 + " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004,"
	                 + " a.aae135,"
	                 + " (select aaa103 from aa10 where aaa100='EAC134' and aaa102=b.eac134) eac134,"
	                 + " decode(c.aac001,null,'无','残疾人') cjr"
	          + " from ac01 a,acn2 b right join acp1 c on c.aac001=b.aac001"
	          + " where a.aac001=b.aac001"
	          + " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)"
	          + " and a.aac001!= 3011687800 "  //该人员没有在系统的死亡信息，但已经死亡的
				+ " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)"
			+ "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='"+jfnd+"' and bbb.eac181='05' and bbb.eac182='1')"; 
			if(eac130 != null && eac130!=""){
				sql = sql + " and b.eac130='"+eac130+"'"; 
			}
			if(eac131 != null && eac131!=""){
				sql = sql + " and b.eac131='"+eac131+"'"; 
			}
			sql = sql + " )"
			+ " order by eac130,eac131,aac003";
		}
	querySQLSim = sql;
	odin.alert(querySQLSim);
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else{
 			alert('请选择缴费年度和人员类型');
 			return false;
 		}


}


