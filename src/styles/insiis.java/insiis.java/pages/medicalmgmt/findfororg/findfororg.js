
var fileNameSim = "医保单位人员导出";
	var sheetNameSim ="医保单位人员导出";
    var querySQLSim = "";
     


 function onQuery(){
 	//alert("11");
		var sql="";
		var sql1="";
	sql1=
"select   d.eab014, a.ezd001 eae020,  c.aac003,c.eac001,c.aae135,c.aac004,b.eac070,d.aab001,e.aab004,b.aac008,d.aab019,e.aab301 , case when    b.aac008='4'   then '终止' when  (  b.aac008='1'  and  a.aac031='3'  ) then '中断'  else '正常' end  cbzt\n" +
"\n" + 
"\n" + 
"\n" + 
"  from ac20ac25 a,ac02 b,ac01 c,ab01 d,ae10 e where a.aaz159=b.aaz159 and b.aac001=a.aac001 and a.aae140=20 and a.aaz001=d.aaz001\n" + 
" and d.aaz001=e.aaz001 and a.aaz001=e.aaz001 and  b.aac001=c.aac001  ";
  if(document.all.aac003.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and c.aac003  like  '%"+document.all.aac003.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+"%' ";
   }
 if(document.all.eac001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and c.eac001 =  '"+document.all.eac001.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+"' ";
   }
    if(document.all.aae135.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 	sql=sql+" and c.aae135 =  '"+document.all.aae135.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+"' ";
   }
    if(document.all.aaz001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and d.aaz001 = "+document.all.aaz001.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
   }
    if(document.all.cbzt.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	if(document.all.cbzt.value=='0'){
    	sql=sql+" and  b.aac008='1'   and  a.aac031 in ('1','2') ";	
    	}
    	if(document.all.cbzt.value=='1'){
    		sql=sql+"  and   b.aac008='1'   and  a.aac031 ='3' ";		
    	}
    	if(document.all.cbzt.value=='2'){//
    		
    		sql=sql+"  and   b.aac008='4' ";	
    	}
    	
    	// 	sql=sql+" and c.ake010<= "+document.all.ake010ed.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
   }

querySQLSim=
"\n" +
"select sbp_public.f_Get_Codeview('EAE020', a.ezd001) 险种 ,  c.aac003 姓名 ,c.eac001 社保编码 ,c.aae135 身份证号 ,sbp_public.f_Get_Codeview('AAC004', aac004)  性别  ,d.aab001 单位编码 ,e.aab004 工作单位 ,sbp_public.f_Get_Codeview('AAC008', b.aac008) 参保状态    ,sbp_public.f_Get_Codeview('AAB019', aab019)  单位类型  ,sbp_public.f_Get_Codeview('EAB014', eab014)  单位属性,sbp_public.f_Get_Codeview('AAB301', e.aab301) 所属行政区 ,sbp_public.f_Get_Codeview('EAC070',b.eac070), case when    b.aac008='4'   then '终止' when  (  b.aac008='1'  and  a.aac031='3'  ) then '中断'  else '正常' end   参保状态\n" + 
"\n" + 
"\n" + 
" from ac20ac25 a,ac02 b,ac01 c,ab01 d,ae10 e where a.aaz159=b.aaz159 and b.aac001=a.aac001 and a.aae140=20 and a.aaz001=d.aaz001\n" + 
"\n" + 
"and d.aaz001=e.aaz001 and a.aaz001=e.aaz001 and  b.aac001=c.aac001   " +sql;



  //document.all.aac003.value=sql1+sql;
		 	  var params = {};
	        params.querySQL = sql1+sql ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
		
}


function getOrgInf(response){
	var aab001=response.data.aab001;
var	   aab004=response.data.aab004;
var  aaz001=response.data.aaz001;
document.all.aaz001.value=aaz001;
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
	

