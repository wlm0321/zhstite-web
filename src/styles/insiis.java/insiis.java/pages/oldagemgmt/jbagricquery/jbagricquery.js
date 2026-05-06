	var fileNameSim = "农村养老缴费信息";
	var sheetNameSim = "农村养老缴费信息";
	var querySQLSim = "";
function sele(){
	seleAcn1(document.all.enc110.value,seleSucc,null);
//	seleInfogrid();
}
function seleSucc(response){

//	document.all.aac001.value=response.data.aac001;
//	document.all.aac003.value=response.data.aac003;
//	document.all.eac001.value=response.data.eac001;
//	document.all.aae135.value=response.data.aae135;
	document.all.aac003f.value=response.data.aac003;
	document.all.eac001f.value=response.data.eac001;
	document.all.aae135f.value=response.data.aae135;
	document.all.aac001.value=response.data.aac001;
//	acn1info(response.data.aac001,acn1Suc,null);
	seleInfogrid();
}
function getPersonnelPropertys(record){

var	aac001 = record.aac001;
	document.all.aac003f.value=record.aac003;
	document.all.eac001f.value=record.eac001;
	document.all.aae135f.value=record.aae135;
	document.all.aac001.value=record.aac001;
	seleInfogrid();
	
 //   acn1info(aac001,acn1Suc,null);
}

function acn1Suc(response){
		var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			
  			ab02Data[i].data.aae022=response.data[i].aae022;
  			ab02Data[i].data.aae024=response.data[i].aae024;
			ab02Data[i].data.aae058=response.data[i].aae058;
			ab02Data[i].data.aae140=response.data[i].aae140;
            ab02Data[i].data.aaz001=response.data[i].aaz001;
            ab02Data[i].data.aab004=response.data[i].aab004;
            ab02Data[i].data.eae045=response.data[i].eae045;
            ab02Data[i].data.enc110=response.data[i].enc110;
  			ab02Data[i].data.eae046=response.data[i].eae046.substring(0,10);	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
	function orgSearch(){
}
	function getUnitsInsureInfo(record){
		document.all.aaz001.value=record.data.aaz001;
		seleInfogrid();
}
	function seleInfogrid(){
//		alert(document.all.aac001.value);
		var sql="select acn1.*,ae10.aab004,acn2.aae006,acn2.eab009,acn2.eab030,acn2.aab301 from acn1 acn1,ae10 ae10,dc01@QMCBZSK acn2,ac02 ac02,ac01 ac01 where acn1.aaz001=ae10.aaz001 and ac01.aac001=acn1.aac001 and ac01.aae135=acn2.aac002 and ac02.aac001=acn1.aac001 and ac02.aae140='14' and ac02.aac008='1' ";
		if(document.all.aaz001.value){
			sql=sql+" and acn1.aaz001="+document.all.aaz001.value
		}
		if(document.all.aac001.value){
		sql=sql+" and acn1.aac001="+document.all.aac001.value;
		}
		sql=sql+" order by acn2.eab009,acn2.eab030";
	//	odin.alert(sql);
		querySQLSim="with aaa as (select * from kc54 where eaz050='1' and aae100='1' )   "+  
		    "select sa.enc110 农保编号,sb.aac003 姓名,sb.aae135 身份证号,sa.aae022 个人应缴金额,sa.aae024 财政应拨款金额,sa.aae058 总金额,(select aaa103 from aa10 where aaa100='AAE140' and aaa102=sa.aae140) 险种类型,sa.aab004 单位名称,sa.eae045 管理费,sa.eae046 缴费日期,"+
			"(select aaa103 from aa10 where aaa100='AAB301' and aaa102=sa.aab301) 区,sa.eab009 乡镇街道,sa.eab030 村社区, sa.aae006 地址,sbp_public.f_Get_Codeview('AAE008', aae008) 银行,kc54.aae009 银行账户名称,kc54.aae010 银行帐号";
		querySQLSim=querySQLSim+" from ("+sql+" ) sa,ac01 sb,aaa kc54 where sa.aac001=sb.aac001 and sb.aac001 =kc54.aac001(+) order by sa.eab009, sa.eab030";
	//	odin.alert(querySQLSim);
		
	//	querySQLSim="select * from ac01 where aae135='330402198107313347'";
		
		odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
	//	ListExcel(querySQLSim,"农村养老缴费信息",sada,null);
	}
	function sada(){
	}
	function expExcelData(){
		expExcel("grid1");
	} 
	function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}

