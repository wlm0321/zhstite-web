var aac001;
var year;
var eae020;
var aac001_old;	
var fileNameSim = "";
var sheetNameSim = "";
var querySQLSim = "";
var DCML="";
var DCMX="";
	
function getPersonnelPropertys(response){
	aac001=response.aac001;
	if(aac001_old==null||aac001_old==""){
		aac001_old=aac001;
	}
	var eac001=response.eac001; 
	if(aac001!=""&&eac001!=""){
		getPersonnelProperty(aac001,getPersonnelPropertySuccess,null);
		getRescueObject(aac001,getResccueObjectSucc);      
	}
}
function getResccueObjectSucc(response){
	if(response.data!=null){
	odin.setSelectValue("hkc326",response.data.hkc326);
	odin.setSelectValue("hkc327",response.data.hkc327);
	}
}
function getPersonnelPropertySuccess(response){ 
	odin.setSelectValue('akc021_str',response.data.akc021);
	odin.setSelectValue('aaa154',response.data.aaa154);
	odin.setSelectValue('eac145',response.data.eac145) ;
  	odin.setSelectValue('eac125',response.data.eac125) ;
  	odin.setSelectValue('eac146',response.data.eac146) ;
  	odin.setSelectValue('eac147',response.data.eac147) ;
  	odin.setSelectValue('eac148',response.data.eac148) ;
  	odin.setSelectValue('aac019',response.data.aac019) ;
  	document.all.eac065.value=response.data.eac065;
	odin.setSelectValue('aaa152',response.data.aaa152) ;
	document.all.aac022.value=response.data.aac022;
	odin.setSelectValue('eac144',response.data.eac144) ;
	odin.setSelectValue('eac075',response.data.eac075) ;
	odin.setSelectValue('eac089',response.data.eac089) ;
	odin.setSelectValue('eac077',response.data.eac077) ;
	odin.setSelectValue('eac078',response.data.eac078) ;
	odin.setSelectValue('aac085',response.data.aac085);
	
	var time11=response.data.aac054.toString();
	if(time11!=''&&time11!=null){
		document.all.aac054_str.value=time11.substring(0,4)+"-"+time11.substring(4,6);
	}else{
		document.all.aac054_str.value="";
	}
	getPersonnelBasicInfo(aac001,getPersonnelBasicInfoSuccess,null);        
}
function getPersonnelBasicInfoSuccess(response){
	document.all.aae135.value=response.data.aae135;
	document.all.aac003.value=response.data.aac003;
	odin.setSelectValue('aaa029',response.data.aaa029);
	odin.setSelectValue('aac004',response.data.aac004);
	
	//出生日期
	var date0=response.data.aac006;
	var date1=Date.parseDate(date0,'Ymd');
	var birthdata=date1.format('Y-m-d');
	if(birthdata==""){
   		document.all.aac006_str.value="";
	}else{
		document.all.aac006_str.value=birthdata;
	}
	odin.setSelectValue('aac005',response.data.aac005);
	odin.setSelectValue('aac009',response.data.aac009);
	document.all.aac010.value=response.data.aac010;
	odin.setSelectValue('aac011',response.data.aac011);
	
	//参加工作日期
	var date3=response.data.aac007;
	if(date3==""){
		document.all.aac007_str.value="";
	}else{
	    document.all.aac007_str.value=date3.substr(0,4)+"-"+date3.substr(4,2)+"-"+date3.substr(6,2);
	}
	odin.setSelectValue('aab301',response.data.aab301);
	odin.setSelectValue('aac012',response.data.aac012);
	odin.setSelectValue('eab009',response.data.eab009);
	odin.setSelectValue('eab030',response.data.eab030);
	odin.setSelectValue('aae147',response.data.aae147);
	odin.setSelectValue('aac014',response.data.aac014);
	odin.setSelectValue('aac015',response.data.aac015);
	odin.setSelectValue('aac020',response.data.aac020);
	odin.setSelectValue('aac017',response.data.aac017);
	document.all.aab401.value=response.data.aab401;
	var aae005=response.data.aae005;
	document.all.aae005_1.value=aae005.toString().substring(0,4);
	document.all.aae005_2.value=aae005.toString().substring(4,13);
	document.all.eac101.value=response.data.eac101;
	document.all.aae007.value=response.data.aae007;
	document.all.aae159.value=response.data.aae159;
	document.all.aae006.value=response.data.aae006;
	document.all.aae013.value=response.data.aae013; 
	document.all.eac149.value=response.data.eac149;
	document.all.aac001_old.value=aac001; 
	odin.setSelectValue('akc058',response.data.akc058);
}
		
function getPersonnelInsuranceInfoSuccess(response){
	var ab02Store=Ext.getCmp("grid1").store;
	var ab02Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		ab02Data[i]=new Ext.data.Record({});
		var aae030=""+response.data[i].aae030;
		var aac033=""+response.data[i].aac033;
		if(aae030.length==6){
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+"01";
		}else{
			ab02Data[i].data.aae030=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
		}
        if(aac033.length==6){
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+"01";
        }else{
        	ab02Data[i].data.aac033=aac033.substr(0,4)+"-"+aac033.substr(4,2)+"-"+aac033.substr(6,2);	
        }	
        ab02Data[i].data.aaz159=response.data[i].aaz159;
        ab02Data[i].data.ezd001=response.data[i].ezd001;
		ab02Data[i].data.aae140=response.data[i].aae140;
		ab02Data[i].data.aae041=aae030.substr(0,4)+"-"+aae030.substr(4,2);
		ab02Data[i].data.aae042=response.data[i].aae031;			
		ab02Data[i].data.aic020=response.data[i].aic020;
		ab02Data[i].data.aaz289=response.data[i].aaz289;
		ab02Data[i].data.aab033=response.data[i].aab033;
	    ab02Data[i].data.eac070=response.data[i].eac070;
		ab02Data[i].data.aac008=response.data[i].aac008;
		ab02Data[i].data.aac031=response.data[i].aac031;
		ab02Data[i].data.aic001=response.data[i].aic001;
		ab02Data[i].data.aae003=response.data[i].aae003;
		ab02Data[i].data.aab004=response.data[i].aab004;
		if(response.data[i].aae036!=null&&response.data[i].aae036!=""){
		   ab02Data[i].data.aae036=odin.Ajax.formatDateTime(response.data[i].aae036);
		}else{
		   ab02Data[i].data.aae036="0";
		}
		ab02Data[i].data.aae031=response.data[i].aae031;
		var aae031=response.data[i].aae031.toString();
		if(aae031.length==8){
			ab02Data[i].data.aae042=aae031.substr(0,4)+"-"+aae031.substr(4,2);
		}else{
			ab02Data[i].data.aae042="0";
		}
		ab02Data[i].data.aac013=response.data[i].aac013;
		ab02Data[i].data.eac066=response.data[i].eac066;
	}  	
	ab02Store.removeAll();
	ab02Store.add(ab02Data);  	
}
Ext.onReady(function(){
	 var sysTime = SysParam.sysdate;
	 var year = sysTime.format('Y');
     document.all.year.value = sysTime.format('Y');
});
var eae020;
function setEae020(){
	for(var i=0;i<document.all.eae020.length;i++){
		if(document.all.eae020[i].checked){
			eae020 = document.all.eae020[i].value;
		}
	}
}
function queryByYearEke(){
	year =document.all.year.value;
  	if(year==""){
  		alert("请输入年份");
  		return;
  	}
  	if(aac001!=null&&aac001!=""){
  		var eae020 = document.all.eae020.value;
  		queryByYear(aac001,year,eae020,getMedicalSuccess,getMedicalfail,null,null);
  	}
}
function getMedicalSuccess(response){
   	odin.setSelectValue("eae020",response.data.eae020);                                                                                                                                    
 	document.all.ekc094.value = response.data.ekc094;                                                                                                                                                                                        
 	document.all.ekc096.value = response.data.ekc096;                                                                                                                                                                                        
 	document.all.ekc098.value = response.data.ekc098;                                                                                                                                                                                        
 	document.all.ekc100.value = response.data.ekc100;                                                                                                                                                                                        
 	document.all.ekc102.value = response.data.ekc102;  
 	if(response.data.eae020=='27'){                                                                                                                                 
 		document.all.ekc101.value = response.data.ekc101; 
 	}  
 	else{                                                                                                         
 		document.all.ekc101.value = response.data.ekc105;
 	}                                                                                                                                                                                                                  
 	document.all.ekc105111.value = response.data.ekc105;  
 	document.all.ekc099111.value = response.data.ekc099;                                                                                                                                  
 	document.all.akc200111.value = response.data.akc200;                                                                                                                                                                                        
 	document.all.ekc200.value = response.data.ekc200;                                                                                                                                                                                        
 	document.all.ekc202.value = response.data.ekc202;                                                                                                                                                                                        
 	document.all.ekc201.value = response.data.ekc201;                                                                                                                                                                                        
 	document.all.ekc097.value = response.data.ekc097;                                                                                                                                                                                        
 	document.all.ekc103.value = response.data.ekc103;                                                                                                                                                                                        
 	document.all.ekc104.value = response.data.ekc104;                                                                                                                                                                                        
 	document.all.ekc095.value = response.data.ekc095;                                                                                                                                                                                        
 	document.all.ekc203.value = response.data.ekc203;                                                                                                                                                                                        
 	document.all.ekc204.value = response.data.ekc204;                                                                                                                                                                                        
 	document.all.ake092.value = response.data.ake092;                                                                                                                                                                                        
 	document.all.ekb002.value = response.data.ekb002;                                                                                                                                                                                        
 	document.all.ekb005.value = response.data.ekb005;                                                                                                                                                                
 	if(response.data.eae020=='31'){
 		document.all.ekb003lixiu.value=response.data.ekb003;
 		document.all.ekb003eryi.value=0;
 	}                                                                                                                                                                                                                                        
 	document.all.ekb004.value = response.data.ekb004;                                                                                                                                                                                    
 	if(response.data.eae020!='31'){
 		document.all.ekb003eryi.value = response.data.ekb003;
 		document.all.ekb003lixiu.value=0;
 	}                                                                                                                                                                                             
 	document.all.zhzc.value =response.data.zhzc;
 	document.all.sbzf.value =odin.round(response.data.ake092-(-response.data.ekb002)-(-response.data.ekb003)-(-response.data.ekb004)-(-response.data.ekb005)-(-response.data.ekb007)-(-response.data.ekb008)-(-response.data.zhzc),2);   
  	document.all.ekb001.value = response.data.ekb001;      
}
function getMedicalfail(){
	odin.setSelectValue("eae020",document.all.eae020.value);
    document.all.ekc099111.value = 0;       
	document.all.ekc094.value = 0;       
  	document.all.ekc096.value = 0;       
  	document.all.ekc098.value = 0;       
  	document.all.ekc100.value = 0;       
  	document.all.ekc102.value = 0;       
  	document.all.ekc101.value = 0;       
  	document.all.ekc105111.value = 0;       
  	document.all.akc200111.value = 0;       
  	document.all.ekc200.value = 0;       
  	document.all.ekc202.value = 0;       
  	document.all.ekc201.value = 0;       
  	document.all.ekc097.value = 0;       
  	document.all.ekc103.value = 0;       
  	document.all.ekc104.value = 0;       
  	document.all.ekc095.value = 0;       
  	document.all.ekc203.value = 0;       
  	document.all.ekc204.value = 0;       
  	document.all.ake092.value = 0;       
  	document.all.ekb002.value = 0;       
  	document.all.ekb005.value = 0;       
  	document.all.ekb003eryi.value =0;    
  	document.all.ekb003lixiu.value=0;    
  	document.all.sbzf.value       =0;   
  	document.all.ekb001.value     =0 ;    
}






//---------------------------------//

function getMedicalAccountInfoByCondition(){
	Ext.getCmp("kc25").store.removeAll();
	getAndSet();
}
function getAndSet(){
	var eke054 = document.all.eke054.value;
	var aa = document.all.ake010end.value;
	var ake010end;
	var ake010beg;
	if(aa!=""){
    	var bb = aa.split('-');
    	ake010end = bb[0] + bb[1] + bb[2];
	}else{
		ake010end = "";
	}
	var aaa = document.all.ake010beg.value;
	if(aaa!=""){
    	var bbb = aaa.split('-');
    	ake010beg = bbb[0] + bbb[1] + bbb[2];
	}else{
		ake010beg = "";
	}
	var bxfs = document.all.bxfs.value;
	var aka030 = document.all.aka030.value;
	//alert(aka030);
	var aka0771 = document.all.aka0771.value;
	 var sql;var sql1;var sql2;var sql3;var sql4;var sql5;var sql7;var sql8 ;var sql9;
	if(eke054!=null&&eke054!=""){
    	 	sql1 = " and a.eke054 = '"+eke054+"'";
	 }else{
	 	sql1 = "";
	 }
	 if(ake010end!=null&&ake010end!=""){
	 	sql2 = " and a.ake010 <= '"+ake010end+"'";
	 }else{
	 	sql2 = "";
	 }
	 if(ake010beg!=null&&ake010beg!=""){
	 	sql3 = " and '"+ake010beg+ "'<=a.ake010";
	 }else{
	 	sql3 = "";
	 }
	 if(bxfs!=null&&bxfs!=""){
	 	if(bxfs=='1'){
	 		sql4=" and a.aka130=51  ";
	 	}
	    else if(bxfs=='2'){
	    	sql4=" and a.aka130=52  ";
	    }
	 }else{
	 	sql4 = "";
	 }
	 if(aka030!=null&&aka030!=""){
	 	sql5 = " and a.aka030 ='"+aka030+"' ";
	 	/*if(aka030=='1'){
			sql=sql+" and a.aka030 ='"+aka030.value+"'";
		}
		else {
			sql=sql+" and a.aka030 ='2' ";
			if(aka030=='2'){
				sql=sql+" and c.akb022 ='1' "; 
			}
			else if(aka030=='3'){
				sql=sql+" and c.akb022 ='5' "; 
			}
			else{
				sql=sql+" and c.akb022 ='6' "; 
			}
		}*/
	 }else{
	 	sql5 = "";
	 }
	if(aka0771!=null&&aka0771!=""){
		sql7 = " and a.aka077 = '"+aka0771+"'";
	}else{
		sql7 = "";
	}
	//sql8 = " order by akc194 desc,aae030 desc,aae031";
	if(aac001!=null&&aac001!=""){
		sql8= " and a.aac001="+aac001+" ";
	}else{
		sql8= "";
	}
	hql= "select distinct a.*,b.aae044,b.akb020,b.ekc005,b.amc020,b.amc028,c.AMC026,c.AAE101,c.EAC101,c.AAE008,c.AAE009,c.AAE010,d.aac003,d.aae135,e.aaz308 aaz3081 "+
		"from kc25 a,kc29 b,mc08 c,ac01 d,mc09 e where a.aae140=40 and a.aaz217=b.aaz217 and a.aac001 =e.aac001(+) and ((a.aaz216=c.aaz217 and a.aka130=51) or (a.aaz217=c.aaz217 and  a.aka130=52)) and d.aac001 = a.aac001 and c.aae100='1' ";
	sql =hql+sql1 + sql2 + sql3 + sql4 + sql5 + sql7 + sql8;
	DCML = "select distinct d.aac003 as 姓名,d.aae135 as 身份证号,a.akc194 as 结算时间,a.aae030 as 开始时间,a.aae031 as 结束时间,a.akc264 as 总费用,a.ame001 as 生育基金,a.ekb065 as 自负现金,"+
		"a.ekb066 as 自付现金,a.akb067 as 现金支付,"+
		"b.aae044 as 医院名称,b.akb020 as 医院编码,b.ekc005 as 临床诊断,b.amc020 as 生育发生日期,b.amc028 as 胎儿数,"+
		"DECODE(c.AMC026,'0106','难产剖宫产','0103','妊娠7个月（含7个月）以上生产或7个月以上早产',c.AMC026) as 津贴类型,"+
		"c.AAE101 as 是否计生,c.EAC101 as 联系电话,(select aaa103 from v_aa10 where aaa100='AAE008' and aaa102=c.AAE008) as 银行名称,c.AAE009 银行账户名,c.AAE010 as 银行卡号 "+
		",a.aaz216 as 结算流水号,a.aaz285 as 原结算流水号  "+
		"from kc25 a,kc29 b,mc08 c,ac01 d where a.aae140=40 and a.aaz217=b.aaz217 and ((a.aaz216=c.aaz217 and a.aka130=51) or (a.aaz217=c.aaz217 and  a.aka130=52)) and d.aac001 = a.aac001 and c.aae100=1 "+sql1 + sql2 + sql3 + sql4 + sql5 + sql7 + sql8;
		//"and a.ake010 <= '20190731' and a.ake010 >= '20190601' and a.aka077=0";
	odin.loadPageGridWithQueryParams("kc25",{querySQL:sql,sqlType:"SQL"});
	//kc25 =setGridValue("kc25");
}


//---------------------------------//

///////////////////////时间控制////////////////////////////////
function changeAae010beg(obj){
	var ake010beg=document.all.ake010beg.value;
	if(ake010beg!=""&&controlDate(obj,ake010beg.length)==false){
		document.all.ake010beg.value="";
		return false;
	}  	
}	
      ///////////////////////时间控制////////////////////////////////
function changeAae010end(obj){
	var ake010end=document.all.ake010end.value;
  	if(ake010end!=""&&controlDate(obj,ake010end.length)==false){
		document.all.ake010end.value="";
  		return false;
  	}  	
}	
function findPersonJbInfoSuccess(response){
	document.all.aae135.value=response.data.aae135;
	document.all.aac003.value=response.data.aac003;
	odin.setSelectValue('aaa029',response.data.aaa029);
	odin.setSelectValue('aac004',response.data.aac004);
	
	//出生日期
	var date0=response.data.aac006;
	var date1=Date.parseDate(date0,'Ymd');
	var birthdata=date1.format('Y-m-d');
	if(birthdata==""){
   		document.all.aac006_str.value="";
	}else{
		document.all.aac006_str.value=birthdata;
	}
	odin.setSelectValue('aac005',response.data.aac005);
	odin.setSelectValue('aac009',response.data.aac009);
	document.all.aac010.value=response.data.aac010;
	odin.setSelectValue('aac011',response.data.aac011);
	
	//参加工作日期
	var date3=response.data.aac007;
	var date2=Date.parseDate(date3,'Ymd');
	var workdata=date2.format('Y-m-d');
	if(workdata==""){
		document.all.aac007_str.value="";
	}else{
	    document.all.aac007_str.value=workdata;
	}
	odin.setSelectValue('aab301',response.data.aab301);
	odin.setSelectValue('aac012',response.data.aac012);
	odin.setSelectValue('eab009',response.data.eab009);
	odin.setSelectValue('eab030',response.data.eab030);
	odin.setSelectValue('aae147',response.data.aae147);
	odin.setSelectValue('aac014',response.data.aac014);
	odin.setSelectValue('aac015',response.data.aac015);
	odin.setSelectValue('aac020',response.data.aac020);
	odin.setSelectValue('aac017',response.data.aac017);
	odin.setSelectValue('aaa084',response.data.aaa084);
	document.all.aab401.value=response.data.aab401;
	document.all.aae005.value=response.data.aae005;
	document.all.eac101.value=response.data.eac101;
	document.all.aae007.value=response.data.aae007;
	document.all.aae159.value=response.data.aae159;
	document.all.aae006.value=response.data.aae006;
	document.all.aae013.value=response.data.aae013; 
}
	
function CurrentInsure(){
    var currentInsure=document.all.currentInsure.checked;
    if(currentInsure==true){
    	document.all.retireInsure.checked=false;
    	document.all.currentAndHistoryInsure.checked=false;
    	document.all.currentInsure.checked=true;
    	document.all.allInsure.checked=false;
    } 
     getPeopleInsuranceInfo(aac001,"","currentInsure",getPersonnelInsuranceInfoSuccess,null);                 	 
}
	 
	
function findPersonInfoSuccess(response){   
	if(response.data.eac145==''){
		var a="0";
		odin.setSelectValue('eac145',a);
	}else{
		odin.setSelectValue('eac145',response.data.eac145) ;
	}
	if(response.data.eac125==''){
		var a="0";
		odin.setSelectValue('eac125',a);
	}else{
		odin.setSelectValue('eac125',response.data.eac125) ;
	}
	if(response.data.eac146==''){
		var a="0";
		odin.setSelectValue('eac146',a);
	}else{
		odin.setSelectValue('eac146',response.data.eac146) ;
	}
	if(response.data.eac147==''){
		var a="0";
		odin.setSelectValue('eac147',a);
	}else{
		odin.setSelectValue('eac147',response.data.eac147) ;
	}
	if(response.data.aaa154==''){
		var a="000";
		odin.setSelectValue('aaa154',a);
	}else{
		odin.setSelectValue('aaa154',response.data.aaa154) ;
	}
	//荣誉年月
	var time11=response.data.aac054;
	var time13=Date.parseDate(time11,'Ym');
	var time14=time13.format('Y-m');
	if(time14==""){
		document.all.aac054_str.value="";
	}else{
	    document.all.aac054_str.value=time14;
	}
	if(response.data.eac148==''){
		var a="0";
		odin.setSelectValue('eac148',a);
	}else{
		odin.setSelectValue('eac148',response.data.eac148) ;
	}
	if(response.data.aac019==''){
		var a="0";
		odin.setSelectValue('aac019',a);
	}else{
		odin.setSelectValue('aac019',response.data.aac019) ;
	}
	document.all.eac065.value=response.data.eac065;	
	if(response.data.akc021==''){
		var a="10";
		odin.setSelectValue('akc021',a);
	}else{
		odin.setSelectValue('akc021',response.data.akc021) ;
	}
	if(response.data.aaa152==''){
		var a="00";
		odin.setSelectValue('aaa152',a);
	}else{
		odin.setSelectValue('aaa152',response.data.aaa152) ;
	}
	document.all.aac022.value=response.data.aac022;
	if(response.data.aac013==''){
		var a="9";
		odin.setSelectValue('aac013',a);
	}else{
		odin.setSelectValue('aac013',response.data.aac013) ;
	}
	if(response.data.eac075==''){
		var a="0";
		odin.setSelectValue('eac075',a);
	}else{
		odin.setSelectValue('eac075',response.data.eac075) ;
	}
	if(response.data.eac089==''){
		var a="0";
		odin.setSelectValue('eac089',a);
	}else{
		odin.setSelectValue('eac089',response.data.eac089) ;
	}
		if(response.data.eac077==''){
		var a="0";
		odin.setSelectValue('eac077',a);
	}else{
		odin.setSelectValue('eac077',response.data.eac077) ;
	}
	if(response.data.eac078==''){
		var a="0";
		odin.setSelectValue('eac078',a);
	}else{
		odin.setSelectValue('eac078',response.data.eac078) ;
	}
	if(response.data.aac085==''){
		var a="0";
		odin.setSelectValue('aac085',a);
	}else{
		odin.setSelectValue('aac085',response.data.aac085) ;
	}
	if(response.data.eac144==''){
		var a="0";
		odin.setSelectValue('eac144',a);
	}else{
		odin.setSelectValue('eac144',response.data.eac144) ;
	}
}
  	//////////////得到人员正在参保的险种//////////////
  	function getPersonnelInsuranceInfoSuccess(response){
  
  		var addStore = Ext.getCmp('grid1').store;
  			addStore.removeAll();
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.aae140 = response.data[i].aae140;
				var date1=response.data[i].aae030.toString();
				var date2=Date.parseDate(date1,'Ymd');
				addData[i].data.aae030=date2.format('Y-m-d');
				addData[i].data.aic001=response.data[i].aic001;
				var date11=response.data[i].aac033.toString();
				var date21=Date.parseDate(date11,'Ymd');
				addData[i].data.aac033=date21.format('Y-m-d');
				addData[i].data.eac070=response.data[i].eac070;
				addData[i].data.aac008=response.data[i].aac008;
				var date12=response.data[i].aab050.toString();
				var date22=Date.parseDate(date12,'Ymd');
				addData[i].data.aab050=date22.format('Y-m-d');
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				var ezd0011=response.data[i].ezd001;	
				if(ezd0011==''){
					addData[i].data.ezd001="00";
				}else{
					addData[i].data.ezd001 = ezd0011;
				}
				addData[i].data.eac066=response.data[i].eac066;
				addData[i].data.aac013=response.data[i].aac013;
				addData[i].data.aic020=response.data[i].aic020;
				addData[i].data.aac031=response.data[i].aac031;
				addData[i].data.aae003=response.data[i].aae003
				
			}
			addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
		}
  	}
  	

 ////////////////////tab触发事件///////////////////////////
    var tab=null;
    function change(tabPanel,newTab,currentTab){
    	if(newTab.getId()=="tab1"){
        	tab="tab1";
        }
        if(newTab.getId()=="tab2"){
        	tab="tab2";
        	var year = document.all.year.value;
        	var eae020 = "";
        	if(aac001!=null&&aac001!=""){
	          queryByYear(aac001,year,eae020,getMedicalSuccess,getMedicalfail,null,null);
	        }
        }
        if(newTab.getId()=="tab3"){
        	tab="tab3";
        	if(aac001!=""&&aac001!=null){
        	   Ext.getCmp("kc51").store.removeAll();
           	   getMedicalInfo(aac001,getMedicalInfoSuccess,getMedicalInfoFail,null,null);
        	}
        }
        if(newTab.getId()=="tab4"){//医保报销明细
            tab="tab4";
        	//getAccountInfo(aac001,getReceiveCardInfoSuccess,getMedicalInfoFail,null,null);
        	if(aac001!=""&&aac001!=null){
        		getAccountSum(aac001,getAccountSumSuccess,getAccountSumFail,null,null);
        		iframe.location.href=contextPath+"/pages/medicalmgmt/medicalquery/medicalAccountQuery.jsp?aac001="+aac001+"";
        	}else{
        		iframe.location.href=contextPath+"/pages/medicalmgmt/medicalquery/medicalAccountQuery.jsp?";
        	}
        }
        if(newTab.getId()=="tab5"){
        	Ext.getCmp("kc25").store.removeAll();
            tab="tab5";
            if(aac001!=""&&aac001!=null){
            	getPageInfo();
            }
        }  
        if(newTab.getId()=="tab6"){//医保黑名单信息
            tab="tab6";
            if(aac001!=""&&aac001!=null){
            	getBlacklistInfo(aac001,getBlacklistInfoSuccess,getBlacklistInfoFail,null,null)
            }
        }
        if(newTab.getId()=="tab7"){//医保黑名单信息
            tab="tab7";
            if(aac001!=""&&aac001!=null){
             	    var params = {};
	        params.querySQL =" select eac055,eac051,eac054 from ac90 where aac001= " +aac001;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('ac90', params);	   	
            	
           // 	getBlacklistInfo(aac001,getBlacklistInfoSuccess,getBlacklistInfoFail,null,null)
            }
        }    
        if(newTab.getId()=="tab8"){
        	tab="tab8";
        	getAbnormalInsure(aac001,getAbnormalInsureSucc,null);
        }                              
	}
	function getAbnormalInsureSucc(response){
		var ab01Store=Ext.getCmp("ab01").store;
		var ab01Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			ab01Data[i] = new Ext.data.Record(response.data[i]);
			ab01Data[i].data.aab001=response.data[i].aab001;
			ab01Data[i].data.aab004=response.data[i].aab004;
			ab01Data[i].data.aae160=response.data[i].aae160;
			ab01Data[i].data.aae035=response.data[i].aae035;
			ab01Data[i].data.aae036=response.data[i].aae036;
			ab01Data[i].data.aae161=response.data[i].aae161;
			ab01Data[i].data.aae011=response.data[i].aae011;
			ab01Data[i].data.aae012=response.data[i].aae012;
			ab01Data[i].data.aae014=response.data[i].aae014;
			ab01Data[i].data.aae015=response.data[i].aae015;
		}
		ab01Store.removeAll();
		ab01Store.add(ab01Data); 
	}
	function getMedicalInfoSuccess(response){
		var gridStore=Ext.getCmp("kc51").store;
       	var rs=new Array(response.data.length);
       	for(i=0;i<response.data.length;i++){
			rs[i] = new Ext.data.Record(response.data[i]);
		}
		gridStore.removeAll();
		gridStore.add(rs);
	}
	function getMedicalInfoFail(){
		//alert("查询无记录");
	}
	function getBlacklistInfoSuccess(response){
	   var gridStore=Ext.getCmp("kc53").store;
       var grid1Data=new Array(response.data.length);
  	   for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.eae020=(response.data[i])[0];
  			grid1Data[i].data.eaz025=(response.data[i])[1];
  			grid1Data[i].data.eaa033=(response.data[i])[2];
  			grid1Data[i].data.eaa034=(response.data[i])[3];
  			grid1Data[i].data.eaz026=(response.data[i])[4];
  			grid1Data[i].data.aae011=(response.data[i])[5];	
  			grid1Data[i].data.aae036=(response.data[i])[6];
  			grid1Data[i].data.aae014=(response.data[i])[7];
  			grid1Data[i].data.aae015=(response.data[i])[8];
  			grid1Data[i].data.aae016=(response.data[i])[9];
  				
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
	}
	function getBlacklistInfoFail(){
		//alert("查询无记录！");
	}
	
	function getAccountSumSuccess(response){
		document.getElementById("citymoney").innerText = odin.round((response.data.sum),2);
	}
	function getAccountSumFail(){
		document.getElementById("citymoney").innerText = odin.round(0.00,2);
        	
		//alert("查询无记录！");
	}
	
    ///////////////////获取领卡信息////////////////////////////////////
    function getReceiveCardInfoSuccess(response){
//    	document.all.aae140city.value=response.data.aae140;
//    	document.all.akc087.value=response.data.ekb029 - response.data.ekb031;
//    	document.all.ekc001.value=response.data.ekb028 - response.data.ekb030;
//    	document.all.medicalMoney.value=document.all.akc087.value + document.all.ekc001.value;
//    	document.all.aae100.value=response.data.aae100;
//    	document.all.eac054.value=response.data.eac054;
//    	
//    	document.all.aae140city.value=response.data.aae140;
//    	document.all.eac005.value=response.data.eac005;
    	
    	document.getElementById("societystate").innerText=response.data.eac054; 
    	document.getElementById("societycard").innerText=response.data.eac051; 
    	document.getElementById("receiveperson").innerText=response.data.eaz044; 
    	document.getElementById("receivetime").innerText=response.data.receivetime; 
    }
    
    function getMedicalBlackListFail(response){
    	 
    }
    
     ////////////////////人员变动信息/////////////////////////
  	 function getPeopleArchiveQuerySuccess(response){
  		var personChangeStore=Ext.getCmp("grid2").store;
  		var personChangeData=new Array(response.data.personInsureChangeLst.length);
  		//alert(odin.encode(response.data.personInsureChangeLst));
  		for(var i=0;i<response.data.personInsureChangeLst.length;i++){
  			personChangeData[i]=new Ext.data.Record({});
  			personChangeData[i].data.aae284=response.data.personInsureChangeLst[i].aae284; 
  			personChangeData[i].data.aae014=response.data.personInsureChangeLst[i].aae014;
  			personChangeData[i].data.aaz002=response.data.personInsureChangeLst[i].aaz002;
  			personChangeData[i].data.aaa121=response.data.personInsureChangeLst[i].aaa121;
  			personChangeData[i].data.changeFlag=response.data.personInsureChangeLst[i].changeFlag;
  			personChangeData[i].data.archiveFlag=response.data.personInsureChangeLst[i].archiveFlag;
  			personChangeData[i].data.propertyFlag=response.data.personInsureChangeLst[i].propertyFlag;	
  			if(response.data.personInsureChangeLst[i].changeFlag==true){
  			    personChangeData[i].data.change="参保关系变更";
  			}
  			if(response.data.personInsureChangeLst[i].archiveFlag==true){
  			    personChangeData[i].data.change="基本信息变更";
  			}  
  			if(response.data.personInsureChangeLst[i].propertyFlag==true){
  				personChangeData[i].data.change="特殊属性变更";
  			}					
            personChangeData[i].data.aae002=response.data.personInsureChangeLst[i].aae002;					
  			personChangeData[i].data.aae217=odin.Ajax.formatDateTime(response.data.personInsureChangeLst[i].aae217);
  			personChangeData[i].data.aae218=odin.Ajax.formatDateTime(response.data.personInsureChangeLst[i].aae218);
  			personChangeData[i].data.aae011=response.data.personInsureChangeLst[i].aae011;		
  			personChangeData[i].data.opseno=response.data.personInsureChangeLst[i].opseno;
  		}  		
  		personChangeStore.removeAll();
  		personChangeStore.add(personChangeData);		
  			
  		//iframe.location.href=contextPath+"/pages/insuredmgmt/archivequery/archivequery_medical.jsp?aac001="+aac001+"";		  		     					
	}  
	
	////////////////回调失败////////////
     function  getPeopleArchiveQueryFail(response){
        odin.showErrorMessage(response);
     }
     
//////////////////获取业务的操作日志////////////////////////////
	function getChangeInfo(grid,rowIndex,e){
        var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
        showOriOpLog(opseno);
	}
	///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aaz002=record.data.aaz002;
       var changeFlag=record.data.changeFlag;
       var archiveFlag=record.data.archiveFlag;
       var propertyFlag=record.data.propertyFlag;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aaz002+","+changeFlag+","+archiveFlag+","+propertyFlag+");'>"+value+"</a>";
	   }   
	}

	





		////////////////////当前参保险种的历史变动信息////////////////////////////////
	function CurrentAndHistoryInsure(){
        var currentAndHistoryInsure=document.all.currentAndHistoryInsure.checked;
        if(currentAndHistoryInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=true;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=false;
        }  
        getPeopleInsuranceInfo(aac001,"","currentAndHistoryInsure",getPersonnelInsuranceInfoSuccess,null);				
	}
	
	
	
		///////////////////////退休险种情况//////////////////////
	function RetireInsure(){
        var retireInsure=document.all.retireInsure.checked;
        if(retireInsure==true){
        	document.all.retireInsure.checked=true;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=false;
        }  
        getPeopleInsuranceInfo(aac001,"('1','2')","retireInsure",getPersonnelInsuranceInfoSuccess,null);		
	}
	
	

//////////////////////////全部//////////////////////////////////// 
	function AllInsure(){
		var allInsure=document.all.allInsure.checked;
        if(allInsure==true){
        	document.all.retireInsure.checked=false;
        	document.all.currentAndHistoryInsure.checked=false;
        	document.all.currentInsure.checked=false;
        	document.all.allInsure.checked=true;
        }  
        getPeopleInsuranceInfo(aac001,"","allInsure",getPersonnelInsuranceInfoSuccess,null);			
	} 
	function openToStop(feiyong,params,record,rowIndex){
		var row= rowIndex;
		var aaz216=record.data.aaz216;
		var aae283=record.data.aae283;
		//var aae283 = document.all.aae283.value;
		var eae020=record.data.eae020;
		var fymx ='费用明细';
		if(aaz216==null){
			fymx="";
		}
        return	"<a href='javascript:showDetail("+aaz216+"," +aae283+"," +eae020+")'>"+fymx+"</a>";		
		
	}
	function showDetail(aaz216,aae283,eae020){
		var aka063 = '0';
		var rs=window.showModalDialog(contextPath+"/pages/maternitymgmt/benefitquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063 ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
	}
	
	function costList(costlist,params,record,rowIndex){
		var row= rowIndex;
		
		 
		var aaz216=record.data.aaz216;
		var eae020=record.data.eae020;
		var aka130=record.data.aka130;
	    var aae283=record.data.aae283;
	    var jsd ='结算单';
	    if(aaz216==null){
	    	jsd="";
	    }
        return	"<a href='javascript:showDetail1("+aaz216+"," +aka130+","+eae020+","+aae283+")'>"+jsd+"</a>";		
		
	}
	function showDetail1(aaz216 ,aka130,eae020,aae283){
		if(aka130=='11'||aka130=='12'||aka130=='13'||aka130=='14'||aka130=='17'){
  			if(eae020=='27'){
  				odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  			else if(eae020=='25'){
  				odin.billPrint("JX03010052","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  			else {
  				odin.billPrint("JX03010002","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  		}
  		else if(aka130=='21'||aka130=='15'||aka130=='16'||aka130=='23'||aka130=='26'||aka130=='27'||aka130=='28'){
  			if(eae020=='27'){
  				odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  			else if(eae020=='25'){
  				odin.billPrint("JX03010051","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  			else {
  				odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH "+aae283,true);
  			} 
  		}
  		else{
  			if(eae020=='25'){
  				odin.billPrint("JX03010051","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  			else{
  					odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH "+aae283,true);
  			}
  		}
	}
	
	function expExcelData(){
		expExcel("ac59");
	}
	function billPrintData(){
		
	}

	function doGridaka030ColSelect(){
		
	}
	function doGridaka130ColSelect(){
		
	}
	function changeToUrl2(){
		
	}

	
	function query(){}
	function clear(){
		document.all.ekc099111.value = "";
	  	document.all.eac003.value = "";
	  	document.all.ekc094.value = "";
	  	document.all.akc200111.value = "";
	  	document.all.ekc097.value = "";
	  	document.all.ekc098.value = "";
	  	document.all.ekc100.value = "";
	  	document.all.ekc101.value = "";
	  	document.all.ekc102.value = "";
	  	document.all.ekc105111.value = "";
	  	document.all.ekc103.value = "";
	  	document.all.ekc104.value = "";
	  	document.all.ekc200.value = "";
	  	document.all.ekc201.value = "";
	  	document.all.ekc202.value = "";
	  	document.all.ekc203.value = "";
	  	document.all.ekc204.value = "";
	  	document.all.ekc095.value = "";
	  	document.all.ake092.value = "";
	  	document.all.ekb001.value = "";
	  	document.all.ekb002.value = "";
	  	document.all.ekb005.value = "";
	  	document.all.ekb003.value = "";
	  	document.all.ekb004.value = "";
	  	document.all.ekc096.value = "";
	}
	function compute(){}
	function save(){}
	
function expPersonInfo(){
	fileNameSim = "导出全部查询结果";
	sheetNameSim = "导出全部查询结果";
	querySQLSim = DCML;
	//odin.alert(DCML);
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim=  DCMX;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}


	function copyAaz216(value, cellmeta, record, rowIndex, columnIndex, store){
		var row= rowIndex;
		var aaz216=record.data.aaz216;
//		var aae283=record.data.aae283;
//		var eae020=record.data.eae020;
		var jslsh =aaz216;
		if(aaz216==null){
			jslsh="";
		}
        return	"<a href='javascript:showAaz216("+aaz216+")'>"+jslsh+"</a>";
		
	}
	function showAaz216(aaz216){
		odin.alert(aaz216);
//		window.clipboardData.setData("Text",aaz216); 
//		alert("已复制<"+aaz216+">到粘贴板!");
	}
	
	function copyAaz285(value, cellmeta, record, rowIndex, columnIndex, store){
		var row= rowIndex;
		var aaz285=record.data.aaz285;
		var yjslsh =aaz285;
		if(aaz285==null){
			yjslsh="";
		}
        return	"<a href='javascript:showAaz285("+aaz285+")'>"+yjslsh+"</a>";
		
	}
	function showAaz285(aaz285){
		odin.alert(aaz285);
	}
	
function opsenoToRollbackUrl(aaz3081){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='打印' onclick='print("+aaz3081+")'/>"
}
function print(aaz3081){
	if(aaz3081==null){
		alert("没有需要打印的数据");
		return ;
	}
	odin.billPrint("JX010101SY","","aaz308 "+aaz3081,true);
} 
function qingKong(){
    odin.reset();	
}

