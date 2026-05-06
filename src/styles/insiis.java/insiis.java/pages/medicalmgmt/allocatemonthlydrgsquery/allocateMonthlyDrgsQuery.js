function getPersonnelPropertys(response){
	document.all.aac001.value = response.aac001; 
}
var data1="";
var sql = "";

 
function onQuery(){
	 var aac001 = document.all.aac001.value;
	 var aae030 = document.all.aae030.value;
	 var aae031 = document.all.aae031.value; 
	 var aaz216 = document.all.aaz216.value; 
	 var querySQL="Select b.Aac003,b.Eac001,a.Aae140,c.Aae044,c.Aaz107,a.Aka030,a.Aka130,Nvl(d.Ekc005, d.Ekc004) Ekc005, " +
       " a.Ake010,a.Aae030,a.Aae031,a.Akc264,a.Ake034,a.Ake036,a.Ake039,a.Ake035,a.Ake026,a.Ake032,a.Eke024, " +
       " a.Ake043,a.Eke048,a.Eke046,a.Eke045 ,Nvl(a.Eke133, 0) + Nvl(a.Eke134, 0) Eke133,a.Akb067, " +
       " Nvl(Decode(Nvl(Round((Select Sum(Total_Allot_Money) From Fzywmx Where Month = Substr(Ake010, 0, 6) " +
       " And Class_Name = a.Aae140 And Bill_No = To_Char(a.Aaz216)) * ((Select Sum(Ake039) From Kc25 " +
       " Where Aaz216 = a.Aaz216 And Aae283 = a.Aae283) /  Decode((Select Sum(Ake039) From Kc25 " +
       " Where Aaz216 = a.Aaz216 And Aae140 = a.Aae140), 0, 1,(Select Sum(Ake039)  From Kc25  " +
       " Where Aaz216 = a.Aaz216 And Aae140 = a.Aae140))),2),0),0,(Select Sum(Total_Allot_Money) " +
       " From Fzywmx  Where Month = Substr(Ake010, 0, 6) And Class_Name = a.Aae140 And Bill_No = To_Char(a.Aaz216)), " +
       " Nvl(Round((Select Sum(Total_Allot_Money)  From Fzywmx Where Month = Substr(Ake010, 0, 6) " +
       " And Class_Name = a.Aae140 And Bill_No = To_Char(a.Aaz216)) * ((Select Sum(Ake039) From Kc25  " +
       " Where Aaz216 = a.Aaz216 And Aae283 = a.Aae283) / Decode((Select Sum(Ake039) From Kc25 " +
       " Where Aaz216 = a.Aaz216 And Aae140 = a.Aae140),0,1,(Select Sum(Ake039)  From Kc25 Where Aaz216 = a.Aaz216 " +
       " And Aae140 = a.Aae140))),2),0)),0) Totalmoney,nvl(Decode(Nvl(Round((Select Sum(t.Add_Score_Money) " +
       " From Fzywmx g, Fzywmx_Apply t Where g.Hisid = t.Hisid And Class_Name = a.Aae140 And Bill_No = To_Char(a.Aaz216)) * " +
       " ((Select Sum(Ake039) From Kc25  Where Aaz216 = a.Aaz216 And Aae283 = a.Aae283) / Decode((Select Sum(Ake039) " +
       " From Kc25 Where Aaz216 = a.Aaz216 And Aae140 = a.Aae140),0,1,(Select Sum(Ake039) From Kc25 Where Aaz216 = a.Aaz216 " +
       " And Aae140 = a.Aae140))),2),0),0,(Select Sum(t.Add_Score_Money) From Fzywmx g, Fzywmx_Apply t Where g.Hisid = t.Hisid " +
       " And Class_Name = a.Aae140  And Bill_No = To_Char(a.Aaz216)), Nvl(Round((Select Sum(t.Add_Score_Money) " +
       " From Fzywmx g, Fzywmx_Apply t Where g.Hisid = t.Hisid And Class_Name = a.Aae140 And Bmi_Code = '330499' " +
       " And g.Total_Amount <> 0  And Pay_Type = '1' And Bill_No = To_Char(a.Aaz216)) * ((Select Sum(Ake039) " +
       " From Kc25 Where Aaz216 = a.Aaz216 And Aae283 = a.Aae283) / Decode((Select Sum(Ake039) From Kc25 " +
       " Where Aaz216 = a.Aaz216 And Aae140 = a.Aae140),0,1,(Select Sum(Ake039) From Kc25 Where Aaz216 = a.Aaz216 " +
       " And Aae140 = a.Aae140))),2),0)),0) Addmoney,Null Clearmoney,a.Aka077,a.Aaz216  " +
       " From Kc25 a, Ac01 b, Kb01 c, Kc29 d Where a.Aac001 = b.Aac001 And a.Aaz107 = c.Aaz107 And a.Aaz217 = d.Aaz217  " +
       " And a.Aka030 = '2' And a.Aae140 In ('20', '25') And a.Aka130 Like '2%'   And a.Aka077 In ('0', '1', '2') " ; 
       
       if(aac001!=""){
            querySQL+=" and a.aac001 = '" + aac001 + "'";
        }
        if(aae030!=""){
            querySQL+=" and a.ake010 >= " + aae030.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "") ;
        }
        if(aae031!=null && aae031!=""){
   	        querySQL+=" and a.ake010 <= " + aae031.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
        } 
        if(aaz216!=""){
            querySQL+=" and a.aaz216 = " + aaz216  ;
        }
        
        querySQL+= " And c.Aaa027 Like '3304%' And c.Akb022 = '1' Order By a.Aaz107, a.Aae140, b.Aac003, a.Aae031 ";
 
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}


function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
} 
 
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}
 
function qingKong() {
 odin.reset();     
 }
   
 

var fileNameSim = "明细记录导出";
var sheetNameSim ="明细记录导出";
var querySQLSim = "";

function expMyExcelMX(){
	fileNameSim = "定点机构拨付明细数据";
	sheetNameSim = "定点机构拨付明细数据";
	
	var sql1="";
 	if((document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0||document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0)
 	&&document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0){
 		alert("请先选择时间！");
 		return;
 	}
 	if(document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aae002="+document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	if(document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake056>="+document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
    if(document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake056<="+document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aaz107="+document.all.aaz107.value;
   	}
	if(document.all.aae011.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aae011="+document.all.aae011.value;
   	}
	if(document.all.eae020.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		var cc=document.all.eae020.value;
		if(document.all.eae020.value==20){
			cc="20,24";
		}
		if(document.all.eae020.value=="100"){
			sql1 += " and a.eke108 in('20','25','27')";
		}else{
			sql1 += " and a.eke108 in("+document.all.eae020.value+" )";
		}
	}
	if(document.all.ekf004.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and b.ekf004='"+document.all.ekf004.value+"'";
	}
	var akb022=document.all.akb022.value;
	if(akb022!=null&&akb022!=""){
		if(akb022=="1"){
			sql1 += " and (b.akb022='"+akb022+"' or b.aaz107 in (31010020014,31010020007,31010020002)) ";
		} else {
			sql1 += " and b.akb022='"+akb022+"'";
		}
	}
	
	//根据DRGs选项查询机构
    var drgs = document.all.drgs.value;
    if(drgs.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
    	if(drgs =='1'){
    	  sql1 += " and (a.aaz107 In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') Or a.aaz107 = 33040020002)";
    	}else{
    	  sql1 += " and (a.aaz107 Not In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') And a.aaz107 <> 33040020002)"
    	}
   	} 
	
	if(akb022=='4' && MDParam.param1=='4'){
    	sql1 += " and b.aaz107 in (31010020014,31010020007,31010020002) " ;
    } else if(akb022=='4' && MDParam.param1=='56') {
    	sql1 += " and b.aaz107 not in (31010020014,31010020007,31010020002) " ;
    }
	var querySQL=" Select b.Aae044 定点机构,a.Aaz107 定点机构编码,f_Getaa10('EAE0201',a.Eke108) 险种类型,a.Aae011 经办人,a.Ake056 经办日期," +
                 " a.Aae030 开始日期,a.Aae031 结束日期,a.Akb065 总费用,a.Ekb009 门诊次数,a.Akb079 住院次数,a.Ekb022 家庭病床人次," +
                 " a.Ekb021 规定病人次,a.Ekb014 + a.Ekb015 + a.Ake046 个人账户,a.Akb068 统筹基金,a.Ekb002 公务员补,a.Ekb005 单位补助," +
	             " a.Ekb017 二乙基金,a.Ekb004 劳模基金,a.Ekb003 离休基金,a.Ekb036 残保基金,a.Ekb034 优抚基金,a.Ekb016 医疗救助, 0 补充保险," +
	             " a.Ekb001 大病保险,a.Ekb103 Drgs支付额,a.Ekb104 本地追加金额,a.Ekb106 住院未列drgs金额,a.Ekb105 异地追加金额," +
	             " a.Ekb108 异地调整,a.Akb094 社保支付,a.Ekb020 审核扣款,a.Akb070 诚信金扣款,a.Akb071 阳光医保审核扣款,a.Akc264 社保实付 " +
				 " from kf24 a,kb01 b " +
				 " where a.eaz002 in ('0', '1') and a.aaz107=b.aaz107 and a.aae016 in('0','1') "+sql1+"";

    querySQL += " Union All Select b.Aae044 定点机构,a.Aaz107 定点机构编码,f_Getaa10('EAE0201', a.Eke108) 险种类型,a.Aae011 经办人,a.Ake056 经办日期," +
                " a.Aae030 开始日期,a.Aae031 结束日期,a.Akb065 总费用,a.Ekb009 门诊次数,a.Akb079 住院次数,a.Ekb022 家庭病床人次," +
                " a.Ekb021 规定病人次,a.Ekb014 + a.Ekb015 + a.Ake046 个人账户,a.Akb068 统筹基金,a.Ekb002 公务员补,a.Ekb005 单位补助," +
                " a.Ekb017 二乙基金,a.Ekb004 劳模基金,a.Ekb003 离休基金,a.Ekb036 残保基金,a.Ekb034 优抚基金,a.Ekb016 医疗救助,0 补充保险," +
                " a.Ekb001 大病保险,0 Drgs支付额,0 本地追加金额,0 住院未列drgs金额,0 异地追加金额,0 异地调整,a.Akb094 社保支付," +
                " a.Ekb020 审核扣款,a.Akb070 诚信金扣款,a.Akb071 阳光医保审核扣款,a.Akc264 社保实付" +
			       " from kf20 a,kb01 b " +
			       " where a.eaz002 in ('0', '1') and a.aaz107=b.aaz107 and a.aae016 in('0','1') "+sql1+"";
    querySQLSim = querySQL; 
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}


