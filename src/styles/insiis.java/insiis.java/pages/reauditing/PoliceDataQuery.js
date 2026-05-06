
 function onQuery(){
		var sql="";
		var sql1="";
	sql1=
"Select Sfzh As Sfzh,"+
      " Xm As Xm,"+
       "decode(Xb,'1','男','2','女','未知') As Xb,"+
       "sbp_public.f_Get_Codeview('AAC005',MZ) As Mz,"+
       "To_Char(Csrq, 'yyyymmdd') As Cbrq,"+
       "Nvl((select qhmc from SB_QZSR_XZQH@JXSMK31 where qhdm=t.HJSSQ),HJSSQ) As Hjssq,"+
       "Nvl((select xzmc from SB_QZSR_XZJDDM@JXSMK31 where xzdm=t.Hjssjd),Hjssjd) As Hjssjd,"+
       "Nvl((select aaa103 from aa10 a where aaa100='HJSSJD' and aaa102=t.Hjssjd),'') As Nbbh,"+
       "decode(ryzt,'0','正常','1','死亡','2','迁出') As Ryzt   "+
     "From v_Jck_Rkjcxx t Where (Sfzh =  '"+document.all.sfzh.value+"' Or '"+document.all.sfzh.value+"' Is Null)"+
   "  and (Xm =  '"+document.all.xm.value+"'  Or '"+ document.all.xm.value+"' Is Null)"+
    "  and  Ryzt in ('0','1','2')";
		    var params = {};
	        params.querySQL = sql1+sql ;
	        params.sqlType = "SQL";
	       // odin.alert(params.querySQL);
	        odin.loadPageGridWithQueryParams('grid1', params);
	        
}
function doReset(){
	odin.reset();
	return;
}
function getOrgInf(response){

	var sfzh=response.data.sfzh;
    var	xm=response.data.xm;
    var xb=response.data.xb;
    var mz=response.data.mz;
    var cbrq=response.data.cbrq;
    var hjssq=response.data.hjssq;
    var hjssjd=response.data.hjssjd;
    var nbbh=response.data.nbbh;
    var ryzt=response.data.ryzt;
//	alert(aab001);
//	alert(aab004);
//	alert(aaz001);
	//document.all.aab001.value=aab001;
	if(aab001!=""){
     //    findOrgInfo(aab001,getOrgInfoSuccess,getOrgInfoFail);
    //     getOrgAccInfo(aaz001,getOrgAccInfoSuccess,null);//单位银行账户信息
	}
	}
	
	  	function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}	
	

