//ODA Generated JavaScript Stub for OutpacientVerifyVS.java.queryFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFundStub.js"></script>

var DCXX="";
var fileNameSim = "";
var sheetNameSim = "";
var querySQLSim = "";

var flagAKE003 = '1';
var mingxibiao = " Kc22 ";
var tablekc25 = " Kc25 ";
var tablekc29 = " Kc29 ";
function query(){
	var aaz216=document.all.aaz216.value;
	var aka063=document.all.aka063.value;
	var aae283=document.all.aae283.value;
	var sql1="select e.gam001,e.eke057,e.ake003,sbp_public.f_Get_Codeview('AKA065',e.aka065) aka065s,e.ake001,e.ake005,e.ake006,e.aka067,e.aka068," +
        	" e.akc226,e.aae019,e.aka069,e.akc228,e.aae283,e.aaz216,e.aaz213,(e.aae019-e.eke022) kbje,e.aaz107,e.aaz217,e.akb020," +
        	" (case when e.aka065=2 then e.aka069 when e.aka065=12 then e.aka069 when e.aka065=16 then e.aka069 else 0 end) zlbl , " +
        	" (case when e.aka065=2 then e.akc228 when e.aka065=12 then e.akc228 when e.aka065=16 then e.akc228 else 0 end) zlje," +
        	" (case when e.aka065=2 then 0 when e.aka065=12 then 0 when e.aka065=16 then 0 else e.aka069 end) zfbl," +
        	" (case when e.aka065=2 then e.akc268+e.eke109 when e.aka065=12 then e.akc268+e.eke109 when e.aka065=16 then e.akc268+e.eke109 else e.eke022 end) zfje," +
        	" v.ake002,e.ake007,v.aka043,v.aka061,v.aka074,v.aka041,v.eke001," +
        	" e.ake006 ake0061,null aka0611,e.aka074 aka0741,null bzl,e.eke001 eke0011," +
        	" e.eke062,e.eke056,e.eke093,to_char(e.eke112,'YYYY-MM-dd hh24:mi:ss') eke112,to_char(e.aae036,'YYYY-MM-dd hh24:mi:ss') aae036," +
        	" e.aka063,v.AAE013,v.AKA070 aka070b,v.EKE047,v.eke004 ";
    DCXX=
		"select f.aab001 	单位编码," +
		" g.aab004   		工作单位 ," + 
		" decode(k.eaz025,'5','黑','6','灰','7','白','8','重','无') 限制类型," +
		" c.eac001 			社保编码 ," +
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
		" e.eke062          超限自费       ," + 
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
		" v.aae013			限制内容		 ";
	var sql=" from  "+tablekc25+" b,"+tablekc29+" a,"+mingxibiao+" e,ac01 c,ab01 f,ae10 g,kc53 k,v_ka02ka03 v " +
			" where b.aaz216=e.aaz216 and b.aae283=e.aae283 and a.aaz217=b.aaz217 " +
			" and c.aac001=b.aac001 and c.aac001=a.aac001 and f.aaz001=b.aaz001 and g.aaz001=f.aaz001"+
			" and k.aac001(+)=a.aac001 and k.eaa033(+)<=a.eke130 and k.eaa034(+)>=a.eke130 and k.aae016(+)='1' and k.eaz026(+)='1' " +
			" and v.ake001=e.ake001 and v.ake003=e.ake003"+
			" and e.aaz216 = "+aaz216+" and e.aae283 = '"+aae283+"' and e.ake003='"+flagAKE003+"'";
 	if(aka063!='null' && aka063!='' && aka063!=null && aka063!='0'){
 		sql += " and e.aka063='"+aka063+"'";	 	 
	}
 	if(document.all.ake001.value){
		sql += " and e.ake001 like '%"+document.all.ake001.value+"%' ";
	}
	if(document.all.ake002.value){
		sql += " and v.ake002 like '%"+document.all.ake002.value+"%' ";
	}
	if(document.all.ake005.value){
		sql += " and e.ake005  like '%"+document.all.ake005.value +"%'";
	}
	if(document.all.ake006.value){
		sql += " and e.ake006 like '%"+document.all.ake006.value+"%' ";
	}
	if(document.all.ake007bg.value){
		sql += " and e.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
	}
	if(document.all.ake007ed.value){
		sql += " and e.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
	}
	sql1 += sql;
	DCXX += sql;
	var params = {};
		params.querySQL = sql1;            
		params.sqlType = "SQL";
	if(flagAKE003=='1'){//药品明细
		odin.loadPageGridWithQueryParams('grid2', params);
	}
	else{
		odin.loadPageGridWithQueryParams('grid3', params);
	}
}
//原版的查询
function query1(){
	var aaz216=document.all.aaz216.value;
	var aka063=document.all.aka063.value;
	var aae283=document.all.aae283.value;
 	var fymxpx= document.all.fymxpx.value;
	if(flagAKE003=='1'){//药品明细
		flagAKE003='1';
		var sql = "select a.gam001,a.eke057, b.ake003 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068," +
	        	" a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213,(a.aae019-a.eke022) kbje," +
	        	" a.aaz107,a.aaz217,a.akb020," +
	        	" (case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) zlbl , " +
	        	" (case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) zlje," +
	        	" (case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) zfbl," +
	        	" (case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) zfje," +
	        	" b.ake002,a.ake007,b.aka043,b.aka061,b.aka074,b.aka041,b.eke001," +
	        	" a.ake006 ake0061,null aka0611,a.aka074 aka0741,null bzl,a.eke001 eke0011," +
	        	" a.eke062,a.eke056,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112," +
	        	" a.aka063,b.AAE013,b.AKA070 aka070b,b.EKE047,b.eke004 " +
	        	" from  "+mingxibiao+" a,ka02 b " +
	        	" where a.ake001=b.ake001 and a.ake003 = '1'" +
	        	" and a.aaz216 = "+aaz216+" and a.aae283 = '"+ aae283+"' "; 
	        DCXX ="select sbp_public.f_Get_Codeview('AKA063',a.aka063) 收费类别,a.ake001 中心编码, b.ake002 中心名称, " +
	        	"b.AKA070 中心剂型,b.EKE047 限制标记, b.eke004 批次,a.ake005 医院编码,a.ake006 医院名称,"+
				"a.aka074 规格,a.aka067 单位,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生时间, " +
				"a.eke056 贴数,a.aka068 单价,a.akc226 数量,a.aae019 金额,a.eke062 超限自费," +
				"(case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) 自负比例,"+ 
				"(case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) 自负金额," +
				"(case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) 自费比例," +
	        	" (case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) 自费金额," +//以前的自付金额
				"(a.aae019-a.eke022)  可报金额," +
				"a.ake007 费用发生日期,a.aka070 剂型, a.eke093 处方号, b.AAE013 限制内容 " +
				"from " +mingxibiao+" a,ka02 b " +
				"where a.ake001=b.ake001 and a.ake003 = '1' and a.aaz216 = "+aaz216+" and a.aae283 = '"+aae283+"' "
 		var sqlt='';
	 	if(aka063!='null' && aka063!='' && aka063!=null && aka063!='0'){
	 		sqlt = sqlt	+" and a.aka063='"+aka063+"'";	 	 
		}
	 	if(document.all.ake001.value){
			sqlt=sqlt+" and a.ake001 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
		}
		if(document.all.ake005.value){
			sqlt=sqlt+" and a.ake005  like '%"+document.all.ake005.value +"%'";
		}
		if(document.all.ake006.value){
			sqlt=sqlt+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
		}
		if(document.all.ake007bg.value){
			sqlt=sqlt+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
		}
		if(document.all.ake007ed.value){
			sqlt=sqlt+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
		}
		sql= sql + sqlt + " union all "+ 
			" select a.gam001,a.eke057,'0',a.ake001,a.ake005,a.ake006,a.aka067,a.aka068," +
			" a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213,(a.aae019-a.eke022) kbje," +
			" a.aaz107,a.aaz217,a.akb020 ,"+
	        " (case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) zlbl , " +
	        " (case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) zlje," +
	        " (case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) zfbl," +
	        " (case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) zfje," +
	        " to_char(b.eka007) ake002,a.ake007,"+
	        " null aka043,null aka061,null aka074,null aka041,null eke001," +
	        " a.ake006 ake0061,null aka0611,a.aka074 aka0741,null bzl,a.eke001 eke0011," +
			" a.eke062,a.eke056,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112," +
			" a.aka063,null AAE013,null aka070b,null EKE047,null eke004 " +
			" from "+mingxibiao+" a,ka05 b " +
			" where a.ake001=b.eka007 and a.ake003 = '1' " +
	 	 	" and a.aaz216 = "+aaz216+" and a.aae283 = '"+ aae283+"' ";  
	 	DCXX = DCXX + sqlt + "union all " +
	 		"select sbp_public.f_Get_Codeview('AKA063',a.aka063) 收费类别,a.ake001 中心编码,to_char(b.eka007) 中心名称, " +
	 		"null 中心剂型,null 限制标记, null 批次,a.ake005 医院编码,a.ake006 医院名称,"+
			"a.aka074 规格,a.aka067 单位,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生时间," +
			"a.eke056 贴数,a.aka068 单价,a.akc226 数量,a.aae019 金额,a.eke062 超限自费," +
			"(case when a.aka065=2 then a.aka069 else 0 end) 自负比例,"+ 
			"(case when a.aka065=2 then a.akc228 else 0 end) 自负金额," +
			"(case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) 自费比例," +
        	" (case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) 自费金额," +//以前的自付金额
			"(a.aae019-a.eke022)  可报金额," +
			"a.ake007 费用发生日期,a.aka070 剂型, a.eke093 处方号, null 限制内容 " +
			"from "+mingxibiao+" a,ka05 b " +
			"where a.ake001=b.eka007 and a.ake003 = '1' and a.aaz216 = "+ aaz216+" and a.aae283 = '"+aae283+"' " ;
		var sql2 ='';
		if(aka063!='null' && aka063!='0'){	 
			sql2=sql2+" and a.aka063='"+aka063+"'";
		}
		if(document.all.ake001.value){
			sql2=sql2+" and b.eka007 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sql2=sql2+" and b.aka110 like '%"+document.all.ake002.value+"%' ";
		}
		if(fymxpx){
			sql2 = sql2 +" order by " + fymxpx;
		}  
		DCXX =DCXX + sql2;
		var params = {};
			params.querySQL = sql+sql2;            
			params.sqlType = "SQL";
		odin.loadPageGridWithQueryParams('grid2', params);
	}	
	if( flagAKE003=='2'){//诊疗明细
		var sql = "select a.gam001,a.eke057 , b.ake003,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228," +
				" a.aae283,a.aaz216,a.aaz213,(a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , " +
		        " (case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) zlbl , " +
		        " (case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) zlje," +
		        " (case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) zfbl," +
		        " (case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) zfje," +
				" b.ake002,a.ake007,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112 , a.aka063 " +
				" from "+mingxibiao+" a,ka03 b where a.ake001=b.ake001 and a.ake003 = '2' " +
				" and a.aaz216 = "+aaz216+" and a.aae283 = '"+aae283+"'"; 	 
		DCXX = "select 	"	+
				"a.ake001				中心编码,\n"+
				"a.ake005				医院编码,\n"+
				"a.ake006				医院目录名称,\n"+
				"a.aka067				单位,\n"+
				"a.aka068				单价,\n"+
				"a.akc226				数量,\n"+
				"a.aae019				金额,\n"+
				"a.aae283				结算次序号,\n"+
				"(a.aae019-a.eke022) 	可报金额,\n"+
		        "(case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) 自负比例,\n " +
		        "(case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) 自负金额,\n" +
		        "(case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) 自费比例,\n" +
		        "(case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) 自费金额,\n" +
				"a.eke062				超限自费标志,\n"+
				"to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生日期  " +
				"from  "+mingxibiao+" a,ka03 b  where a.ake001=b.ake001 and  a.ake003 = '2' " +
				"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 	
		var sqlt='';	
 		if(aka063!='null' && aka063!='0'){	 	 	 
 	 		sql=sql	+"  and a.aka063='"+aka063+"'";	 
 	 	}
 	 	if(document.all.ake001.value){
			sqlt=sqlt+" and a.ake001 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
		}
		if(document.all.ake005.value){
			sqlt=sqlt+" and a.ake005 like '%"+document.all.ake005.value +"%'";
		}
		if(document.all.ake006.value){
			sqlt=sqlt+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
		}
		if(document.all.ake007bg.value){
			sqlt=sqlt+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
		}
		if(document.all.ake007ed.value){
			sqlt=sqlt+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
		}
 	 	sql=sql+sqlt+ " union all "+
 	 		"select a.gam001,a.eke057 ,'0',a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228," +
 	 		"a.aae283,a.aaz216,a.aaz213,(a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020," +
	        "(case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) zlbl , " +
	        "(case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) zlje," +
	        "(case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) zfbl," +
	        "(case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) zfje," +
 	 		"b.eka007 ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063  " +
 	 		"from  "+mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '2' " +
	        " and a.aaz216 = "+aaz216+" and a.aae283 = '"+aae283+"'"; 
		DCXX = DCXX + sqlt+ "union all select 	"+	
			"a.ake001				中心编码,\n"+
			"a.ake005				医院编码,\n"+
			"a.ake006				医院目录名称,\n"+
			"a.aka067				单位,\n"+
			"a.aka068				单价,\n"+
			"a.akc226				数量,\n"+
			"a.aae019				金额,\n"+
			"a.aae283				结算次序号,\n"+
			"(a.aae019-a.eke022) 	可报金额,\n"+
	        "(case when a.aka065=2 then a.aka069 when a.aka065=12 then a.aka069 else 0 end) 自负比例,\n " +
	        "(case when a.aka065=2 then a.akc228 when a.aka065=12 then a.akc228 else 0 end) 自负金额,\n" +
	        "(case when a.aka065=2 then 0 when a.aka065=12 then 0 else a.aka069 end) 自费比例,\n" +
	        "(case when a.aka065=2 then a.akc268+a.eke109 when a.aka065=12 then a.akc268+a.eke109 else a.eke022 end) 自费金额,\n" +
			"a.eke062				超限自费标志,\n" +
			"to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生日期 " +
			" from "+mingxibiao+" a,ka05 b  where a.ake001=b.eka007 and  a.ake003 = '2' " +
			" and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 
		var sql2="";
 	 	if(aka063!='null' && aka063!='0'){	  
 	 		sql2=sql2	+"  and a.aka063='"+aka063+"'"; 
 	 	}
 	 	if(document.all.ake001.value){
			sql2=sql2+" and b.eka007 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sql2=sql2+" and b.aka110 like '%"+document.all.ake002.value+"%' ";
		}
 	 	if(fymxpx){
 	 		sql2 = sql2 +" order by " + fymxpx;
 	 	}
		DCXX = DCXX +sql2;
 	    var params = {};
			params.querySQL = sql+ sql2+" order by   aka063, eke112 ";
			params.sqlType = "SQL";
		odin.loadPageGridWithQueryParams('grid3', params);
	}
}
function beforeTabChange(tabPanel,newTab,currentTab){
	var aaz216=document.all.aaz216.value;
	var aka063=document.all.aka063.value;
	var aae283=document.all.aae283.value; 
	if(newTab.getId()=="tab1"){//药品明细
		flagAKE003='1';
	}
	else{
		flagAKE003='2';
	}
	query();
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
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function  rowDB(grid,rowIndex,e){	
	var ds=grid.store.data;    	
	var obj ={};
  		obj.ake001=ds.itemAt(rowIndex).get('ake001');
 		obj.ake003=ds.itemAt(rowIndex).get('ake003');
	if(obj.ake003=='1'){
		obj.biaoji="1";
		obj.xianshi="1";
//		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");
	}
	if(obj.ake003=='2'){
 		obj.biaoji="1";
		obj.xianshi="1";
//		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
	}
}
function expPersonInfo(){
	fileNameSim = "医保待遇明细";
	sheetNameSim ="医保待遇";
    querySQLSim = DCXX;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp"); 
}
/**
function medListquery(query){
	var sql =" select a.eke057 ,b.ake003,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068," +
			" a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213,(a.aae019-a.eke022) kbje," +
			" a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl ," +
			" (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje," +
			" (case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje,b.ake002,a.ake007," +
			" a.aka070,a.aka074," +
			" a.eke062,a.eke056,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112," +
			" a.aka063,b.AAE013,b.AKA070 aka070b,b.EKE047,b.eke004  " +
			" from " +mingxibiao+" a,ka02 b " +
			" where a.ake001=b.ake001 and  a.ake003 = '1' " +
 			" and a.aaz216 = "+query.aaz216+"  and a.aae283 = '"+query.aae283+"' "; 
	DCXX ="select sbp_public.f_Get_Codeview('AKA063',a.aka063) 收费类别,a.ake001 中心编码, b.ake002 中心名称, b.AKA070 中心剂型,b.EKE047 限制标记, b.eke004 批次,a.ake005 医院编码,a.ake006 医院名称,"+
		"a.aka074 规格,a.aka067 单位,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生时间, a.eke056 贴数,a.aka068 单价,a.akc226 数量,a.aae019 金额,"+
		"a.eke062 超限自费,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) 自付金额,(a.aae019-a.eke022)  可报金额,(case when a.aka065=2 then a.aka069 else null end) 自负比例,"+ 
		"(case when a.aka065=2 then a.akc228 else null end) 自负金额,(case when a.aka065=2 then null else a.aka069 end) 自费比例, a.ake007 费用发生日期,"+
		"a.aka070 剂型, a.eke093 处方号, b.AAE013 限制内容    from " +mingxibiao+" a,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1' and a.aaz216 = "+query.aaz216+"  and a.aae283 = '"+query.aae283+"' "
	var sql1="";
	if(query.aka063!='null'){
		sql1=sql1	+" and a.aka063='"+query.aka063+"'";
	}
	DCXX = DCXX+ sql1 + "union all " +
		"select sbp_public.f_Get_Codeview('AKA063',a.aka063) 收费类别,a.ake001 中心编码, to_char(b.eka007) 中心名称, null 中心剂型,null 限制标记, null 批次,a.ake005 医院编码,a.ake006 医院名称,"+
		"a.aka074 规格,a.aka067 单位,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生时间,a.eke056 贴数,a.aka068 单价,a.akc226 数量,a.aae019 金额,"+
		"a.eke062 超限自费,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) 自付金额,(a.aae019-a.eke022)  可报金额,(case when a.aka065=2 then a.aka069 else null end) 自负比例, "+
		"(case when a.aka065=2 then a.akc228 else null end) 自负金额,(case when a.aka065=2 then null else a.aka069 end) 自费比例,a.ake007 费用发生日期,"+
		"a.aka070 剂型, a.eke093 处方号, null 限制内容 from  "+mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
 	 	"and a.aaz216 = "+query.aaz216+"  and a.aae283 = '"+query.aae283+"' " ;
	sql=sql+ sql1+ " union all "+ 
		"select a.eke057  ,'0',a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213 , ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ,(case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007)       ake002   ,a.ake007,a.aka070  ,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063,null AAE013, null aka070b,null EKE047, null  eke004   from  " 
		+mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
		" and a.aaz216 = "+query.aaz216+"  and a.aae283 = '"+query.aae283+"' "; 	 
	var sql2="";
	if(query.aka063!='null'){	 
		sql2=sql2+" and a.aka063='"+query.aka063+"'";
	}
	DCXX = DCXX + sql2;
	var params = {};
		params.querySQL = sql ;
		params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid2', params);
}
function beforeTabChange(tabPanel,newTab,currentTab){
	var aaz216=document.all.aaz216.value;
	var aka063=document.all.aka063.value;
	var aae283=document.all.aae283.value; 
	if(newTab.getId()=="tab1"){//药品明细
		flagAKE003='1';
		var sql = "select a.eke057, b.ake003 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje , b.ake002 ,a.ake007 ,a.aka070,a.aka074,a.eke062 ,a.eke056,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  , a.aka063,b.AAE013,b.AKA070 aka070b,b.EKE047,b.eke004   " +
			" from  "+mingxibiao+" a  ,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1'" +
			" and a.aaz216 = "+aaz216+"  and a.aae283 = '"+ aae283+"'"; 	 
 		DCXX ="sbp_public.f_Get_Codeview('AKA063',a.aka063) 收费类别,a.ake001 中心编码, b.ake002 中心名称, b.AKA070 中心剂型,b.EKE047 限制标记, b.eke004 批次,a.ake005 医院编码,a.ake006 医院名称,"+
			"a.aka074 规格,a.aka067 单位,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生时间, a.eke056 贴数,a.aka068 单价,a.akc226 数量,a.aae019 金额,"+
			"a.eke062 超限自费,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) 自付金额,(a.aae019-a.eke022)  可报金额,(case when a.aka065=2 then a.aka069 else null end) 自负比例,"+ 
			"(case when a.aka065=2 then a.akc228 else null end) 自负金额,(case when a.aka065=2 then null else a.aka069 end) 自费比例, a.ake007 费用发生日期,"+
			"a.aka070 剂型, a.eke093 处方号, b.AAE013 限制内容    from " +mingxibiao+" a,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1' and a.aaz216 = "+ aaz216+"  and a.aae283 = '"+ aae283+"' "
		var sqlt="";
	 	if(aka063!='null'){	  
			sqlt=sqlt	+" and a.aka063='"+aka063+"'";
		} 		
	 	if(document.all.ake001.value){
			sqlt=sqlt+" and a.ake001="+document.all.ake001.value;
		}
		if(document.all.ake002.value){
			sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
		}
		if(document.all.ake005.value){
			sqlt=sqlt+" and a.ake005="+document.all.ake005.value;
		}
		if(document.all.ake006.value){
			sqlt=sqlt+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
		}
		if(document.all.ake007bg.value){
			sqlt=sqlt+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
		}
		if(document.all.ake007ed.value){
			sqlt=sqlt+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
		}
		DCXX = DCXX + sqlt + "union all " +
 	 				"select sbp_public.f_Get_Codeview('AKA063',a.aka063) 收费类别,a.ake001 中心编码, to_char(b.eka007) 中心名称, null 中心剂型,null 限制标记, null 批次,a.ake005 医院编码,a.ake006 医院名称,"+
					"a.aka074 规格,a.aka067 单位,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生时间,a.eke056 贴数,a.aka068 单价,a.akc226 数量,a.aae019 金额,"+
					"a.eke062 超限自费,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) 自付金额,(a.aae019-a.eke022)  可报金额,(case when a.aka065=2 then a.aka069 else null end) 自负比例, "+
					"(case when a.aka065=2 then a.akc228 else null end) 自负金额,(case when a.aka065=2 then null else a.aka069 end) 自费比例,a.ake007 费用发生日期,"+
					"a.aka070 剂型, a.eke093 处方号, null 限制内容 from  "+mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
 	 				"and a.aaz216 = "+ aaz216+"  and a.aae283 = '"+ aae283+"' " ;
		sql=sql+sqlt+ " union all "+ 
				" select a.eke057  ,'0',a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213 , " +
				" ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , " +
				" (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ," +
				" (case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007) ake002,a.ake007,a.aka070,a.aka074,a.eke062," +
				" a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063 ,null AAE013,null aka070b,null EKE047,null eke004 " +
				" from "+mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
 	 			" and a.aaz216 = "+aaz216+"  and a.aae283 = '"+ aae283+"' "; 	 
		var sql2 ="";
 	 	if(aka063!='null'){	 
 	 		sql2=sql2	+" and a.aka063='"+aka063+"'";
 	 	}
		if(document.all.ake001.value){
			sql2=sql2+" and b.eka007 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sql2=sql2+" and b.aka110 like '%"+document.all.ake002.value+"%' ";
		}
		DCXX = DCXX + sql2 ;
		var params = {};
	        params.querySQL = sql+ sql2+" order by   aka063, eke112 ";
	        params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('grid2', params);
	}	
    if(newTab.getId()=="tab2"){//诊疗明细
    	flagAKE003='2';
	    var sql = "select a.eke057 , b.ake003,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112 , a.aka063 from  "+mingxibiao+" a,ka03 b  where a.ake001=b.ake001 and  a.ake003 = '2' " +
	    		" and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 	 
		DCXX = "select 	"	+
				"a.ake001				中心编码,\n"+
				"a.ake005				医院编码,\n"+
				"a.ake006				医院目录名称,\n"+
				"a.aka067				单位,\n"+
				"a.aka068				单价,\n"+
				"a.akc226				数量,\n"+
				"a.aae019				金额,\n"+
				"a.aae283				结算次序号,\n"+
				"( a.aae019-a.eke022) 可报金额,\n"+
				"a.aka069				自费比例,\n"+
				"a.eke022				超限自费,\n"+
				"a.eke062				超限自费,\n"+
				"to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生日期  " +
				"from  "+mingxibiao+" a,ka03 b  where a.ake001=b.ake001 and  a.ake003 = '2' " +
				"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 	 
		var sqlt='';	
		if(aka063!='null'){	 
			sqlt=sqlt	+"  and a.aka063='"+aka063+"'";
		}
 	 	if(document.all.ake001.value){
			sqlt=sqlt+" and a.ake001="+document.all.ake001.value;
		}
		if(document.all.ake002.value){
			sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
		}
		if(document.all.ake005.value){
			sqlt=sqlt+" and a.ake005="+document.all.ake005.value;
		}
		if(document.all.ake006.value){
			sqlt=sqlt+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
		}
		if(document.all.ake007bg.value){
			sqlt=sqlt+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
		}
		if(document.all.ake007ed.value){
			sqlt=sqlt+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
		}
 	 	sql=sql+sqlt+ " union all "+ 
 	 		"select a.eke057 ,'0',a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, " +
 	 		"( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.eka007 ake002 ,a.ake007 ,a.eke062," +
 	 		"to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063  from  "+mingxibiao+" a,ka05 b  " +
 	 		"where a.ake001=b.eka007 and  a.ake003 = '2' " +
	    	"and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'";
		DCXX =  DCXX + sqlt+ "union all select 	"+	
			"a.ake001				中心编码,\n"+
			"a.ake005				医院编码,\n"+
			"a.ake006				医院目录名称,\n"+
			"a.aka067				单位,\n"+
			"a.aka068				单价,\n"+
			"a.akc226				数量,\n"+
			"a.aae019				金额,\n"+
			"a.aae283				结算次序号,\n"+
			"( a.aae019-a.eke022) 可报金额,\n"+
			"a.aka069				自费比例,\n"+
			"a.eke022				超限自费,\n"+
			"a.eke062				超限自费,\n" +
			"to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') 费用发生日期 " +
			" from  "+mingxibiao+" a,ka05 b  where a.ake001=b.eka007 and  a.ake003 = '2' " +
			"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 
			var sql2="";	 
		if(aka063!='null'){	 
			sql2=sql2	+"  and a.aka063='"+aka063+"'";
		}
 	 	if(document.all.ake001.value){
			sql2=sql2+" and b.eka007 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sql2=sql2+" and b.aka110 like '%"+document.all.ake002.value+"%' ";
		}
		DCXX = DCXX+ sql2;	  
		var params = {};
	        params.querySQL = sql+sql2+" order by   aka063, eke112 ";
	        params.sqlType = "SQL";
		odin.loadPageGridWithQueryParams('grid3', params);
	}    
}
*/


