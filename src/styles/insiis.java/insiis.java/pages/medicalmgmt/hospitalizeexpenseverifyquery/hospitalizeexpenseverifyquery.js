
	var fileNameSim = "结算记录导出";
	var sheetNameSim ="结算记录导出";
    var querySQLSim = "";
	var DCML="";
	var DCMX="";
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
function query(){
	Ext.getCmp("grid2").store.removeAll();
	var querySQL="";
	var querySQL2="select null gad001,null gah001,null gag002,null eaz025s,null eae020,null aka130,sum(decode(aae283,1,greatest(trunc(a.eke131-a.eke130),1),0)) eke052," +
			" sum(eke060) eke060,sum(akb081) akb081,sum(akb081+eke060) lzfy,sum(elc007) elc007,sum(aka151) aka151," +
			" sum(b.akb067) akb067,sum(b.akc264) akc264,null aka077,null aae283,null ake010,null aaz218,null aaz216,null aaz217," +
			" null eac001,null aac003,null aae135,null aac004,null nianling,null akc021,null akb020,null akc190,null ake023,null ekz024," +
			" null ekc005,null akc196,null eke130,null eke131,null ake020,null aae044,null aab004,sum(nvl(b.ake029,0)+nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0)) bcdb," +
			" sum(b.elc007-b.ake029-nvl(b.eke133,0)-nvl(b.eke134,0)-nvl(b.eke135,0)-nvl(b.ake069,0)) sbzf,null akc194,sum(ake034) ake034,sum(ake036) ake036,sum(ake039) ake039,sum(ake035) ake035," +
			" sum(ake026) ake026,sum(ake032) ake032,sum(eke024) eke024,sum(ake043) ake043,sum(b.ake046) ake046," +
			" sum(eke048) eke048,sum(eke046) eke046,sum(nvl(eke045,0)) eke045,sum(decode(b.eae020,'25',0,b.ake029)) ake029,sum(decode(b.eae020,'25',(b.ake029+nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0)),nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0))) dbbx," +
			" sum(ekb065) ekb065,sum(ekb066) ekb066,sum(nvl(b.eke133,0)) eke133,sum(nvl(b.eke134,0)) eke134,sum(nvl(b.eke050,0)) eke050,sum(nvl(b.ake069,0)) ake069 " +
			" from kc29 a,kc25 b,ac01 c,ae10 d,kc53 e " +
			" where b.aaz001=d.aaz001 and a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217 " +
			" and e.aac001(+)=a.aac001 and e.eaa033(+)<=a.eke130 and e.eaa034(+)>=a.eke130 And b.Aka077  In ('0', '1', '2') and e.aae016(+)='1' and e.eaz026(+)='1' "+document.all.bcyl.value;
	var querySQL1="select a.gad001,a.gah001,a.gag002,decode(e.eaz025,'5','黑','6','灰','7','白','8','重') eaz025s,b.eae020,b.aka130," +
			" decode(aae283,1,greatest(trunc(a.eke131-a.eke130),1),0) eke052,b.eke060,b.akb081,b.akb081+b.eke060 lzfy, " +
			" b.elc007,b.aka151,b.akb067,b.akc264,b.aka077,b.aae283,b.ake010,a.aaz218,b.aaz216,b.aaz217,c.eac001,c.aac003,c.aae135,c.aac004," +
			" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) nianling ," +
			" b.akc021,a.akb020,a.akc190,a.ake023,a.ekz024,a.ekc005,a.akc196,to_char(a.eke130,'YYYY-MM-DD') eke130, to_char(a.eke131,'YYYY-MM-DD') eke131," +
			" a.ake020,aae044 ,d.aab004 ,b.ake029+nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0) bcdb,(b.elc007-b.ake029-nvl(b.eke133,0)-nvl(b.eke134,0)-nvl(b.eke135,0)-nvl(b.ake069,0)) sbzf,to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') akc194, " +
			" b.ake034,b.ake036,b.ake039,b.ake035,b.ake026,b.ake032,b.eke024,b.ake043,b.ake046 ake046,b.eke048,b.eke046,nvl(b.eke045,0) eke045," +
			" decode(b.eae020,'25',0,b.ake029) ake029,decode(b.eae020,'25',(b.ake029+nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0)),(nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0))) dbbx,b.ekb065,b.ekb066," +
			" nvl(b.eke133,0) eke133,nvl(b.eke134,0) eke134,nvl(b.eke050,0) eke050,nvl(b.ake069,0) ake069 " +
			" from kc29 a,kc25 b,ac01 c,ae10 d,kc53 e " +
			" where b.aaz001=d.aaz001 and a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217 " +
			" and e.aac001(+)=a.aac001 and e.eaa033(+)<=a.eke130 And b.Aka077  In ('0', '1', '2') and e.eaa034(+)>=a.eke130 and e.aae016(+)='1' and e.eaz026(+)='1' "+document.all.bcyl.value;
	DCML= 	
		"select sbp_public.f_Get_Codeview('AKA077',b.aka077)	退费标志," + 
		" decode(e.eaz025,'5','黑','6','灰','7','白','8','重')	限制类型," +
		" c.aac003		姓名 ," + 
		" c.eac001   	社保编号," + 
		" c.aae135   	身份证," + 
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004)		性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005		临床诊断  ," + 
		" a.akc196		疾病编码  ," + 
		" b.aaz216 		结算流水号," + 
		" to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') 结算时间," + 
		" b.ake010 		结算日期," + 
		" to_char(a.eke130,'YYYY-MM-DD') 开始时间," + 
		" to_char(a.eke131,'YYYY-MM-DD') 结束时间," + 
		" decode(aae283,1,greatest(trunc(a.eke131-a.eke130),1),0)		床日数," + 
		" b.eke060		乙类自负," + 
		" b.aka151		起付线," + 
		" b.akb081		医保费用," + 
		" b.akb081+b.eke060		列支费用," + 
		" b.akc264		总费用," + 
		" b.ake034		当年账户," +
		" b.ake036		历年账户," +
		" b.ake046       共济账户," +
		" b.ake039		统筹基金," +
		" b.ake035		公务员补助,"+
		" b.ake026		单位补助," +
		" b.ake032		二乙基金," +
		" b.eke024		劳模基金," +
		" b.ake043		离休基金," +
		" b.eke048		残联基金," +
		" b.eke046		优抚基金," +
		" nvl(b.eke045,0)		民政救助," +
		" decode(b.eae020,'25',0,ake029)		补充保险," +
		" decode(b.eae020,'25',(nvl(ake029,0)+nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0)),nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0))		大病保险," +
		" nvl(b.eke133,0)		普通大病保险, " +
		" nvl(b.eke134,0)		备案大病保险, " +
		" nvl(b.eke050,0)		工会互助," +
		" nvl(b.ake069,0)		大病无忧," +
		" b.ekb066		自费现金, " +
		" b.ekb065		自负现金," +
		" b.akb067		现金支付," + 
		" (b.elc007-b.ake029-nvl(b.eke133,0)-nvl(b.eke134,0)-nvl(b.eke135,0)-nvl(b.ake069,0)) 社保支付 ," + 
		" nvl(b.ake029,0)+nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0)		补充大病," + 
		" b.elc007		合计支付," + 
		" sbp_public.f_Get_Codeview('EAE020',b.eae020) 险种类型," + 
		" sbp_public.f_Get_Codeview('AKC021',  b.akc021)		待遇类别," + 
		" d.aab004		工作单位 ," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)		报销类型," + 
		" a.aae044		就诊医院 ," + 
		" a.ake023		就诊科室," + 
		" a.ekz024	 	病案号 ," + 
		" a.ake020   	床位号 ," + 
		" a.akc190   	住院号 " + 
		" from kc29 a,kc25 b,ac01 c,ae10 d,kc53 e " +
		" where b.aaz001=d.aaz001 and a.aaz218=b.aaz218 and c.aac001=a.aac001 and a.aaz217=b.aaz217"+
		" and e.aac001(+)=a.aac001 and e.eaa033(+)<=a.eke130 And b.Aka077  In ('0', '1', '2') and e.eaa034(+)>=a.eke130 and e.aae016(+)='1' " +
		" and e.eaz026(+)='1' "+document.all.bcyl.value;
			
	DCMX=
		"select f.aab001 	单位编码," +
		" g.aab004   		工作单位 ," + 
		" decode(k.eaz025,'5','黑','6','灰','7','白','8','重','无') 限制类型," +
		" c.eac001 			社保编码 ," +
		" c.aae135 			身份证," +
		" c.aac003 			姓名 ," +
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004)         性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005   		诊断疾病  ," + 
		" sbp_public.f_Get_Codeview('EAE020',  b.eae020)         险种," + 
		" sbp_public.f_Get_Codeview('AKC021',  b.akc021)         待遇类别," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)         报销类型," + 
		" e.eke093           处方号        ," +
		" sbp_public.f_Get_Codeview('AKA063',  e.aka063)         收费类别," + 
		" sbp_public.f_Get_Codeview('AKA065',  e.aka065)         自负分类," + 
		" e.ake001           中心编码      ," + 
		" e.ake005           医院编码      ," + 
		" v.ake002           中心名称      ," + 
		" e.ake006           医院名称      ," + 
		" e.aka070           剂型          ," + 
		" e.aka074           规格          ," + 
		" e.aka067           单位          ," + 
		" to_char(e.eke112,'YYYY-MM-dd hh24:mi:ss')           费用发生时间   ," +
		" to_char(e.aae036,'YYYY-MM-dd hh24:mi:ss')           费用上传时间   ," +
		" e.eke056           贴数          ," +
		" e.aka068           单价          ," + 
		" e.akc226           数量          ," + 
		" e.aae019           金额          ," + 
		" e.eke062           超限自费       ," + 
		" (case when e.aka065=2 then e.aka069 when e.aka065=12 then e.aka069 else 0 end)        自负比例      	," + 
		" (case when e.aka065=2 then e.akc228 when e.aka065=12 then e.akc228 else 0 end)        自负金额      	," + 
		" (case when e.aka065=2 then 0 when e.aka065=12 then 0 else e.aka069 end)               自费比例      	," + 
		" (case when e.aka065=2 then e.akc268+e.eke109 when e.aka065=12 then e.akc268+e.eke109 else e.eke022 end)  自费金额  		," + 
		" (e.aae019-e.eke022) 	可报金额  ,"+
		" v.aka043			招标通用名	,"+
		" v.aka061			招标商品名	,"+
		" v.aka074			招标规格		,"+
		" v.aka041			招标转换比	,"+
		" v.eke001			招标生产厂家	,"+
		" e.ake006   		医院名称      ,"+
		" e.ake006			医院商品名	,"+
		" e.aka070    		医院剂型      ,"+
		" e.aka074			医院规格		,"+
		" null				医院包装量	,"+
		" e.eke001			医院生产厂家	,"+
		" a.aae044  		就诊医院  	,"+
		" a.ake023  		就诊科室  	,"+
		" v.aae013			限制内容		 "+
		" from kc22 e,kc25 b,kc29 a,ac01 c,ab01 f,ae10 g,kc53 k,v_ka02ka03 v " +
		" where b.aaz216=e.aaz216 and b.aae283=e.aae283 and a.aaz217=b.aaz217 and b.aka077='0' " +
		" and c.aac001=b.aac001 and c.aac001=a.aac001"+document.all.bcyl.value+" and f.aaz001=b.aaz001 and g.aaz001=f.aaz001"+
		" and k.aac001(+)=a.aac001 and k.eaa033(+)<=a.eke130 and k.eaa034(+)>=a.eke130 and k.aae016(+)='1' and k.eaz026(+)='1' " +
		" and v.ake001=e.ake001 and v.ake003=e.ake003";
			
	if(document.all.aaz107.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.aaz107 = "+document.all.aaz107.value;
	}
	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.ake010 >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");
	}
	if(document.all.aka077.value.replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.aka077 like '%"+document.all.aka077.value +"%'";
	}
	if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.ake010 <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");
	}
	if(document.all.aka030.value.toString().replace(/(-)/g,"").length>0){
		if (document.all.aka030.value.toString()=='1' ){
			querySQL=querySQL+" and b.aka030 = '"+document.all.aka030.value+"' ";
		}else{
			if(document.all.aka030.value.toString()=='2'){
				querySQL=querySQL+" and b.aka030 = '"+document.all.aka030.value+"' and b.aaz107 in(select aaz107 from kb01 where akb022='1' " +
						" or aaz107 in ('31010020014','31010020007','31010020002')) ";
			} 
			else if(document.all.aka030.value.toString()=='3'){
		 		querySQL=querySQL+" and b.aaz107 like '3304%' and b.aka030='2' and b.aaz107 in (select aaz107 from kb01 where akb022='5') ";
		 	}else if(document.all.aka030.value.toString()=='5'){
		 		querySQL=querySQL+" and b.aka030='2' and b.aaz107 in (select aaz107 from kb01 where akb022 in ('3','6')) ";
		 	}
		 	else{
		 		querySQL=querySQL+" and b.aka030='2' and b.aaz107 in (select aaz107 from kb01 where akb022='4'" +
		 				" and aaz107 not in ('31010020014','31010020007','31010020002')) ";
		 	}  	
		}
	}
	if(document.all.eac001.value){
		querySQL=querySQL+" and c.eac001 = '"+document.all.eac001.value+"'";
	}
	if(document.all.aaz216s.value){
		querySQL=querySQL+" and b.aaz216="+document.all.aaz216s.value+" ";
	}
	var eae020=document.all.eae0201.value.replace(/(-)/g,"");
	if(eae020.length>0){
		if(eae020=='22'){
			querySQL=querySQL+" and b.eae020 in('20','24') and b.akc021<>'31' ";
		}else if(eae020=='33'){
	 		querySQL=querySQL+" and b.eae020 in('20','24') ";
		}else if(eae020=='42'){
			querySQL=querySQL+" and b.eae020 in('20','24','29') and b.akc021<>'31' ";
		}else if(eae020=='43'){
	 		querySQL=querySQL+" and b.eae020 in('20','24','29') ";
		}else if(eae020=='44'){
			querySQL=querySQL+" and b.eae020 in('20','24','29','27') and b.akc021<>'31' ";
		}else if(eae020!='31'){
	 		querySQL=querySQL+" and b.eae020='"+eae020+"' and b.akc021<>'31'";
		}else{
	 		querySQL=querySQL+" and b.akc021 = '31'";	
		}
	}
    var sql9="";
    var sql10="";
    var ywlx=document.all.ywlx.value;
    var aka042=document.all.aka042.value;
    if(ywlx!=null&&ywlx!=""){
	 	if(ywlx=='1'){
	 		sql9=" '11','12','13','14','17','19'  ";
	 	}
	    if(ywlx=='2'){
	    	if(aka042!=null&&aka042!=""){
	    		sql9=" '21','22','23','24','25','27','28','29'  ";
	    		sql10=" and a.aka042="+aka042;
	    	}else{
	    		sql9=" '21','22','23','24','25','27','28','29'  ";
	   		}
	    }
	    if(ywlx=='3'){
	    	sql9=" '15','16'  ";//门诊规定病 
	    }
	    if(ywlx=='4'){
	    	sql9=" '26' "; //家庭病床
	    }
	    if(ywlx=='5'){
	    	sql9=" '18' "; //慢性病门诊
	    }
	    querySQL=querySQL+" and b.aka130 in("+sql9+")"+sql10;  
    }
 	document.all.aaz216.value="";
 	document.all.aae283.value="";
 	DCML += querySQL+" order by b.ake010 desc ";
 	DCMX += querySQL+" order by b.aac001, b.ake010 desc ";
 	querySQL=querySQL2+querySQL+" union all "+querySQL1+querySQL+" order by ake010 desc ";
// 	odin.alert(querySQL);
	odin.loadPageGridWithQueryParams("grihd1",{querySQL:querySQL,sqlType:"SQL"});
	//document.all.sql.value=DCML;
}


function queryExpMasterSuccess(response){
	Ext.getCmp("grihd1").store.removeAll();
	Ext.getCmp("grid2").store.removeAll();
	Ext.getCmp("grid3").store.removeAll();
	var grid1Store=Ext.getCmp("grihd1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eac001=(response.data[i])[1];
		grid1Data[i].data.aac003=(response.data[i])[2];
		grid1Data[i].data.aka130=(response.data[i])[3];
		grid1Data[i].data.akb020=(response.data[i])[4];
		grid1Data[i].data.aaz217=(response.data[i])[0];
		grid1Data[i].data.akc190=(response.data[i])[5];
		grid1Data[i].data.ake023=(response.data[i])[6];
		grid1Data[i].data.ekc004=(response.data[i])[7];
		grid1Data[i].data.aae030=(response.data[i])[8];
		grid1Data[i].data.ake020=(response.data[i])[9];
		grid1Data[i].data.aaz216=(response.data[i])[10];
		grid1Data[i].data.ake024=(response.data[i])[11];
		grid1Data[i].data.ake010=(response.data[i])[12];
		grid1Data[i].data.akc021=(response.data[i])[13];
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function doDbClick1(grid,rowIndex,event){
	var ds=grid.store.data;
	var dto={};
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	var aka063=ds.itemAt(rowIndex).get("aka063");
    var aae283=ds.itemAt(rowIndex).get("aae283");
    if(aae283==null){
    	return;
    }
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063 ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data	;
	var aaz216 =ds.itemAt(rowIndex).get("aaz216");
	document.all.aaz216.value=aaz216;
	var aae283=ds.itemAt(rowIndex).get("aae283");
	document.all.aae283.value=aae283;
	var sql=" select aaz214,aaz217,aaz216,aae283,aka063,eke050,eke051,eke052,eke022, aae013,eke053 from kc28 where aaz216= "+aaz216+" and aae283="+aae283;
	sql=sql+" union all select null,null,null,null,'合计',sum(nvl(eke050,0)) eke050 ,sum(nvl(eke051,0))eke051,sum(nvl(eke052,0))eke052,sum(nvl(eke022,0))eke022, null,sum(nvl(eke053,0))eke053 from kc28 where aaz216= "+aaz216+" and aae283="+aae283;
	  
	var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid2', params);
}
//function doDbClick11111111111111111111(grid,rowIndex,event){
//	var ds=grid.store.data	;
//	document.all.aaz216.value=ds.itemAt(rowIndex).get("aaz216");
//	var aaz216 =document.all.aaz216.value;
//	var sql=" select a.aac001,b.ake003,a. eke057,a.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,(a.aae019-eke022) kbje" +
//	 		" from kc22 a ,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1' and a.aaz216 = " + aaz216    ;
//	var params = {};
//		params.querySQL = sql;
//		params.sqlType = "SQL";
//	odin.loadPageGridWithQueryParams('grid2', params);
//}
function beforeTabChange(tabPanel,newTab,currentTab){
	var aaz216=document.all.aaz216.value;
	if(aaz216==null||aaz216==""){
		return;
	}
	if(newTab.getId()=="tab1"){//药品明细
		var sql=" select a.aac001,a.eke057,a.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,(a.aae019-eke022) kbje" +
	 			" from kc22 a ,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1' and a.aaz216 = " + aaz216    ;
		var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	   	odin.loadPageGridWithQueryParams('grid2', params);
	}	
	if(newTab.getId()=="tab2"){//诊疗明细
		var sql=" select a.aac001,a.eke057,a.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,(a.aae019-eke022) kbje" +
	 			" from kc22 a,ka03 b where a.ake001=b.ake001 and a.ake003 = '2' and a.aaz216 = " + aaz216    ;
 		var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
		odin.loadPageGridWithQueryParams('grid3', params);
	}    
}

function itemQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid2").store;
	var grid1Data = new Array(response.data.queryList_yp.length);
	for(var i=0;i<response.data.queryList_yp.length;i++){	
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.ake010=document.all.ake010.value;
		grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
		grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
		grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
		grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
		grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
		grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
		grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
		grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
		grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
		grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
		grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
		grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
		grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
		grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
		grid1Data[i].data.kbje=(response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8];
		if((response.data.queryList_yp[i])[15] == null){
			grid1Data[i].data.akc265 = 0;
			grid1Data[i].data.akc269 = '0';
			grid1Data[i].data.aka075 = '2';
			grid1Data[i].data.aaz212 = 0;
		}else{
			grid1Data[i].data.akc265 = (response.data.queryList_yp[i])[15];
			grid1Data[i].data.akc269 = (response.data.queryList_yp[i])[16];
			grid1Data[i].data.aka075 = (response.data.queryList_yp[i])[17];
			grid1Data[i].data.aaz212 = (response.data.queryList_yp[i])[18];
		}
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
	
	var grid2Store=Ext.getCmp("grid3").store;
	var grid2Data = new Array(response.data.queryList_zl.length);
	for(var i=0;i<response.data.queryList_zl.length;i++){	
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.ake010=document.all.ake010.value;
		grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
		grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
		grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
		grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
		grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
		grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
		grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
		grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
		grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
		grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
		grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
		grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
		grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
		grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
		grid2Data[i].data.kbje=(response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8];
		if((response.data.queryList_zl[i])[15] == null){
			grid2Data[i].data.akc265 = 0;
			grid2Data[i].data.akc269 = '0';
			grid2Data[i].data.aka075 = '2';
			grid2Data[i].data.aaz212 = 0;
		}else{
			grid2Data[i].data.akc265 = (response.data.queryList_zl[i])[15];
			grid2Data[i].data.akc269 = (response.data.queryList_zl[i])[16];
			grid2Data[i].data.aka075 = (response.data.queryList_zl[i])[17];
			grid2Data[i].data.aaz212 = (response.data.queryList_zl[i])[18];
		}
	}
	grid2Store.removeAll();
	grid2Store.add(grid2Data);
}

function save(){
	odin.getGridJsonData("grid2"); 	
	odin.getGridJsonData("grid3"); 	
	odin.submit(document.MedDetListForm2,saveSuccess,null);
}

function saveSuccess(){
	alert("扣款成功！");
	Ext.getCmp("grid2").store.removeAll();
	Ext.getCmp("grid3").store.removeAll();
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae030bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function click (){
	if(document.all.aaz216.value=="" ){
		alert("请先选择费用");
		return;
	}
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+document.all.aaz216.value+"&aae283="+document.all.aae283.value+"&aka063=null"  ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}

function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
	
	var aae283=record.data.aae283;
	var aaz216=record.data.aaz216;
	var eae020=record.data.eae020;
	var aka130=record.data.aka130;
	var fla='结算单';
	if(aaz216==null){
		fla="";
	}
    return	"<a href='javascript:showDetail1("+aaz216+"," +aka130+","+eae020+","+aae283+")'>"+fla+"</a>";		
	
}
function showDetail1(aaz216 ,aka130,eae020,aae283){
	if(aaz216==null){
		alert("该列为统计列");
		return;
	}
    if(aka130=='12'||aka130=='13'||aka130=='14'||aka130=='17'||aka130=='11'||aka130=='18'){
  		if(eae020=='27'){
  			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
  		}
  		else if(eae020=='25'){
  			odin.billPrint("JX03010052","","JSID "+aaz216+" JSCXH " +aae283,true);
  		}
  		else { 
  			odin.billPrint("JX03010002","","JSID "+aaz216+" JSCXH " +aae283,true);
  		}
  	}
  	else if(aka130=='21'||aka130=='15'||aka130=='23'||aka130=='26'||aka130=='27'||aka130=='28'){
		if(eae020=='27'){
			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else if(eae020=='25'){
			odin.billPrint("JX03010051","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else {
			odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
	}
	else{
		if(eae020=='25'){
			odin.billPrint("JX03010051","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else {
			odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
	}
}
function expPersonInfo(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim = DCMX;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
	
	

