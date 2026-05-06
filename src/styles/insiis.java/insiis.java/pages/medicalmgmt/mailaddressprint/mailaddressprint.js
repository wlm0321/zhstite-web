
var fileNameSim = "委托银行导出";
	var sheetNameSim ="委托银行导出";
    var querySQLSim = "";
     

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doake010(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
	}
	 function onQuery(){
	 	var sql="";
	 	if(document.all.aae145.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 		alert("	请先选择打印方式");
	 	}
	 	if(document.all.aae145.value=='11'){ //委托银行发放
	 	    	var sql1=" select ltrim(trim(to_char(c.elc007-c.ake029,'00000000000.00' )),0) sbzf ,   b.aae010,b.aae009 , a.aac003  , a.eac001,  c.aaz216, c.aae283   ,c.ake010  "+
	 	    	" from ac01 a,kc54 b ,kc25 c,kc29 d  where a.aac001=c.aac001 and b.aac001(+)=d.aac001  and d.aae145=b.aae145(+)  and d.aae145='11' and c.aka030='1' and c.aaz217=d.aaz217  and c.aka077='0'  and c.elc007-c.ake029>0 "     ;                                                                   
                                                                                                  
              if(document.all.ake010bg.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and c.ake010>= "+document.all.ake010bg.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
    	 } 
    	       if(document.all.ake010ed.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and c.ake010<= "+document.all.ake010ed.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
    	 }
    	     	 var eae020=document.all.eae020.value.replace(/(^\s*)|(\s*$)/g, "");
    	      if(eae020.length>0){
    	      	if(eae020=='20'){
    	      		sql=sql+" and c.eae020 in (20,24)";
    	      	}else{
    	      		sql=sql+" and c.eae020= "+eae020;
    	      	}
    	      }
    	    var params = {};
	        params.querySQL =sql1+ sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);	                                                                                     
      //     document.all.ake010ed.value=sql1;               
        fileNameSim = "委托银行导出";
	    sheetNameSim ="委托银行导出";     
querySQLSim="select  a.aac003  姓名, a.eac001 社保编号   , ltrim(trim(to_char(c.elc007-c.ake029,'00000000000.00' )),0)  金额 ,b.aae009 银行账户名称 ,   b.aae010 银行账号 ,c.ake010 结算时间 \n" +
"  from ac01 a,kc54 b ,kc25 c,kc29 d  where a.aac001=c.aac001 and  b.aac001(+)=d.aac001  and d.aae145=b.aae145(+)   and d.aae145='11' and c.aka030='1' and c.aaz217=d.aaz217  and c.aka077='0'  and c.elc007-c.ake029>0  and d.aae016='1' and d.eaz002='1'  "+ sql;
                                                                          
	 	}                                                                                              
                                                                                                        
        if(document.all.aae145.value=='12'){ //委托邮寄发放
        		var sql1="select ltrim(trim(to_char(c.elc007-c.ake029,'00000000000.00' )),0) sbzf ,   b.eac016  , b.eac014 , b.eac015 , a.aac003  , a.eac001,  c.aaz216, c.aae283," +
        				" ltrim(trim(to_char(ceil((decode(greatest(mod(c.elc007-c.ake029,50000),200),200,2,decode(least(mod(c.elc007-c.ake029,50000),5000),5000,50,mod(c.elc007-c.ake029,50000)*0.01))+floor((c.elc007-c.ake029)/50000)*50)*100)/100,'00000000000.00' )),0)  youfei,c.ake010 "+
           	" from ac01 a,kc54 b ,kc25 c,kc29 d  where a.aac001=c.aac001 and  b.aac001(+)=d.aac001  and d.aae145=b.aae145(+)   and d.aae145='12'  and c.aka030='1'  and c.aka077='0'  and c.aaz217=d.aaz217  and c.elc007-c.ake029>0  and d.aae016='1' and d.eaz002='1'  "     ;                                                                   
                                                                                                  
              if(document.all.ake010bg.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and c.ake010>= "+document.all.ake010bg.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
    	 } 
    	       if(document.all.ake010ed.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	 	sql=sql+" and c.ake010<= "+document.all.ake010ed.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
    	 }
    	 var eae020=document.all.eae020.value.replace(/(^\s*)|(\s*$)/g, "");
    	      if(eae020.length>0){
    	      	if(eae020=='20'){
    	      		sql=sql+" and c.eae020 in (20,24)";
    	      	}else{
    	      		sql=sql+" and c.eae020= "+eae020;
    	      	}
    	      }
    	    var params = {};
	        params.querySQL = sql1+ sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);	 
	 fileNameSim = "邮寄导出";
	 sheetNameSim ="邮寄导出";     
querySQLSim=
"select  a.aac003 姓名 , a.eac001 社保编号 ,   ltrim(trim(to_char(c.elc007-c.ake029,'00000000000.00' )),0)  金额 ,   b.eac016 收款人邮政编码  , b.eac014 收款人姓名 , b.eac015  收款人地址,\n" +
" ltrim(trim(to_char(ceil((decode(greatest(mod(c.elc007-c.ake029,50000),200),200,2,decode(least(mod(c.elc007-c.ake029,50000),5000),5000,50,mod(c.elc007-c.ake029,50000)*0.01))+floor((c.elc007-c.ake029)/50000)*50)*100)/100,'00000000000.00' )),0)   邮费,c.ake010 结算时间 "+
"           from ac01 a,kc54 b ,kc25 c,kc29 d  where a.aac001=c.aac001 and  b.aac001(+)=d.aac001  and d.aae145=b.aae145(+)   and d.aae145='12'  and c.aka030='1'  and c.aka077='0'  and c.aaz217=d.aaz217  and c.elc007-c.ake029>0 and d.aae016='1' and d.eaz002='1' " + sql ;
    
	      //  document.all.ake010ed.value=sql1+ sql;
	       
        }                                                                                             
 	 
	 }
	 
function	 save1(){
	 	if(document.all.aae145.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 		alert("请先选择打印方式");
	 	}
	 	var aae145=document.all.aae145.value.replace(/(^\s*)|(\s*$)/g, "");
	 	var ake010bg=document.all.ake010bg.value.replace(/-/g,"");
	    var ake010ed=document.all.ake010ed.value.replace(/-/g,"");
	     var eae020=document.all.eae020.value;
	 	  if(eae020=='20'){
	 	  	eae020= '20','24' ;
	 	  }else{
	 	  	eae020="'"+eae020+"'";
	 	
	 	  }
	 	
	 	
	 	if(aae145=='11'){//委托银行发放
//	 		  alert(ake010bg);
//	 		    alert(ake010ed);
  	odin.billPrint("JX03010009","","aae145 "+aae145+" ake010bg '"+ake010bg+"' ake010ed '"+ake010ed+"' eae020  "+ eae020+"  ",true); 
	 	}
	 	if(aae145=='12'){//
	 		  
  	odin.billPrint("JX03010010","","aae145 "+aae145+" ake010bg '"+ake010bg+"' ake010ed '"+ake010ed+"' eae020  "+ eae020+" ",true); 
	 	}
	 	
	   
 
}
function cl( ){
	
	//alert();
	if(document.all.aae145.value=="11"){//委托银行发放
	Ext.getCmp('grid2').show();
		 setTimeout(Ext.getCmp('grid1').hide(),100);
		 	
	}
	if(document.all.aae145.value=="12"){//委托邮寄发放
		Ext.getCmp('grid1').show();
    	 setTimeout(Ext.getCmp('grid2').hide(),100);
	}
 
}

  	function expPersonInfo(){
 
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}	



