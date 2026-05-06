var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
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
	odin.loadDataForSelectStore('eac131','EAB030',eac130,null,true);
}

function expPersonInfo(){
	var jfnd = document.all.jfnd.value;
	var lx = document.all.lx.value;
//	alert(lx);
	var eac130 = document.all.eac130.value;
	var eac131 = document.all.eac131.value;
	fileNameSim="居民医保特殊人员比对";
    sheetNameSim="表1";
     	if(jfnd!=null && jfnd!='' && lx!=null && lx!=''){
			var sql = "";
			if(lx=="01"){
			sql = sql + " select eac130 镇街道,eac131 村社区,eac001 社保编码,aac003 姓名,aac004 性别,aae135 身份证,eac133 居民医保系统的标志,hkc009 民政系统的标志";
			sql = sql+ " from ( ";
			sql = sql  + " select a.aac001," 
			 					+ "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130,"
			 					+ "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131,"
			                 + " a.eac001,"
			                 + " a.aac003,"
			                 + " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004,"
			                 + " a.aae135,"
			                 + " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133,"
			                 + " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009"
			          + " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1') and bb.hkc023 != '2'" ;
						if(eac130 != null && eac130!=""){
							sql = sql + " and aa.eab009='"+eac130+"'"; 
						}
						if(eac131 != null && eac131!=""){
							sql = sql + " and aa.eab030='"+eac131+"'"; 
						}	
					sql = sql + " ) c on b.aac001=c.aac001 and c.hkc009 in ('1','2')"
			          + " where a.aac001=b.aac001"
					  + " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)"
					  + " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)"
					+ "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='"+jfnd+"' and bbb.eac181='01' and bbb.eac182='1')"; 
			sql = sql + " )"
					  + " order by eac130,eac131,aac003";
			
		}else if(lx=="02"){
			sql = sql + " select eac130 镇街道,eac131 村社区,eac001 社保编码,aac003 姓名,aac004 性别,aae135 身份证,eac133 居民医保系统的标志,hkc009 民政系统的标志";
			sql = sql + " from ( ";
			sql = sql + " select a.aac001," 
					+ "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130,"
					+ "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131,"
	                 + " a.eac001,"
	                 + " a.aac003,"
	                 + " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004,"
	                 + " a.aae135,"
	                 + " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133,"
	                 + " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009"
	          + " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1')";
	          			if(eac130 != null && eac130!=""){
							sql = sql + " and aa.eab009='"+eac130+"'"; 
						}
						if(eac131 != null && eac131!=""){
							sql = sql + " and aa.eab030='"+eac131+"'"; 
						}	
			sql = sql + "	) c on b.aac001=c.aac001 and c.hkc009 in ('3','4')"
	          + " where a.aac001=b.aac001"
	          + " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)"
	          + " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)"
	          + "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='"+jfnd+"' and bbb.eac181='02' and bbb.eac182='1')" 
			  + " and (20141231-a.aac006 <=160000 or 20141231-a.aac006 >=600000)"
	                + " and (b.eac133 not in ('04') or b.eac133 is null)";
			sql = sql + " )"
			+ " order by eac130,eac131,aac003";
	
		}else if(lx=="03"){
			sql = sql + " select eac130 镇街道,eac131 村社区,eac001 社保编码,aac003 姓名,aac004 性别,aae135 身份证,eac133 居民医保系统的标志,hkc009 民政系统的标志";
			sql = sql + " from ( ";
			sql = sql + " select a.aac001," 
			+ "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130,"
			+ "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131,"
	                 + " a.eac001,"
	                 + " a.aac003,"
	                 + " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004,"
	                 + " a.aae135,"
	                 + " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133,"
	                 + " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009"
	          + " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1')";
	          	if(eac130 != null && eac130!=""){
					sql = sql + " and aa.eab009='"+eac130+"'"; 
				}
				if(eac131 != null && eac131!=""){
					sql = sql + " and aa.eab030='"+eac131+"'"; 
				}	
				sql = sql + " ) c on b.aac001=c.aac001 and c.hkc009 in ('3','4')"
	          + " where a.aac001=b.aac001"
	          + " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)"
	          + " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)"
	          + "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='"+jfnd+"' and bbb.eac181='03' and bbb.eac182='1')"
	                + " and (b.eac133 not in ('02') or b.eac133 is null)";
			sql = sql + " )"
			+ " order by eac130,eac131,aac003";
		}else if(lx=="20"){
			sql = sql + " select eac130 镇街道,eac131 村社区,eac001 社保编码,aac003 姓名,aac004 性别,aae135 身份证,eac133 居民医保系统的标志,hkc009 民政系统的标志";
			sql = sql + " from ( ";
			sql = sql + " select a.aac001," 
					+ "(select aaa103 from aa10 where aaa100='EAB009' and aaa102=c.eab009) eac130,"
					+ "(select aaa103 from aa10 where aaa100='EAB030' and aaa102=c.eab030) eac131,"
	                 + " a.eac001,"
	                 + " a.aac003,"
	                 + " (select aaa103 from aa10 where aaa100='AAC004' and aaa102=a.aac004) aac004,"
	                 + " a.aae135,"
	                 + " (select aaa103 from aa10 where aaa100='EAC133' and aaa102=b.eac133) eac133,"
	                 + " (select aaa103 from aa10 where aaa100='HKC009' and aaa102=c.hkc009) hkc009"
	          + " from ac01 a,acn2 b right join (select bb.aac001,aa.hkc009,aa.eab009,aa.eab030 from hkc1 aa,hkc2 bb where aa.hkc001=bb.hkc001 and aa.aae100='1' and (bb.hkc305 is null or bb.hkc305='1')";
	          			if(eac130 != null && eac130!=""){
							sql = sql + " and aa.eab009='"+eac130+"'"; 
						}
						if(eac131 != null && eac131!=""){
							sql = sql + " and aa.eab030='"+eac131+"'"; 
						}	
			sql = sql + " and aa.aab301='330411' ";
			sql = sql + " ) c on b.aac001=c.aac001 and c.hkc009 in ('3','4')"
	          + " where a.aac001=b.aac001"
	          + " and not exists(select 1 from adf6 aaa where aaa.de_cardid = a.aae135)"
	          + " and a.aac001 not in (select aac001 from rujh_temp_sw_20141023)"
	          + "and a.aac001 not in (select aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.aae100='1' and bbb.eac177='"+jfnd+"' and bbb.eac181='20' and bbb.eac182='1')" 
//			  + " and (20141231-a.aac006 <=160000 or 20141231-a.aac006 >=600000)"
	                + " and (b.eac133 not in ('04') or b.eac133 is null)";
			sql = sql + " )"
			+ " order by eac130,eac131,aac003";
		}
	querySQLSim = sql;
//	odin.alert(querySQLSim);
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else{
 			alert('请选择缴费年度和人员类型');
 			return false;
 		}


}


