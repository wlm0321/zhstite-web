function clear(){
		odin.reset();
	}
	
function query(){
    var jyhaaa = document.all.jyhaaa.value;
    var qlsxbh = document.all.qlsxbh.value;
    var sfzhm = document.all.sfzhm.value;
    var aab301 = document.all.aab301.value;
   
   var sql1="select rownum nump ,rownum nump1 ,rownum nump2 ,rownum nump3 ,a.* from (select distinct id,cmd,c.aga001,aae036,c.aaz308,d.aab301,d.aac003 from task_table c,zy_jy d where  c.aaz308 = d.aaz308(+) and cmd not in ('7201','7202') ";
    if(jyhaaa!=""){
      sql1+=" and cmd="+jyhaaa;
   }
   if(qlsxbh!=""){
      sql1+=" and c.aga001= '"+qlsxbh+"'";
   }
   if(sfzhm!=""){
      sql1+=" and d.aac002= '"+sfzhm+"'";
   }
   if(aab301 != null && aab301 != ""){
   	  sql1 += " and d.aab301 ='"+aab301+"'";
   }
   sql1+=" and aae016='0' and aae100='1' order by aae036 desc) a  ";
   odin.loadPageGridWithQueryParams("tasktable",{querySQL:sql1,sqlType:"SQL"});
}

function opsenoToRollbackUrl(nump){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='下载' onclick='down("+nump+")'/>"
}

function tiaozhuanzonghe(nump2){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='综合查询' onclick='tz2("+nump2+")'/>"
}

function tiaozhuan(nump1){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='跳转' onclick='tz("+nump1+")'/>"
}

function down(nump){
	
	var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump-1); 
	downjy(aa.get("aaz308"),aa.get("cmd"),downsucc,null,null,null);
}

function tz(nump1){
   var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump1-1); 
   
   if(aa.get("cmd")=="7102"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz7102succfun,null,null,null);
   }else if(aa.get("cmd")=="7104"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz7104succfun,null,null,null);
   }else if(aa.get("cmd")=="7106"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz7106succfun,null,null,null);
   }else if(aa.get("cmd")=="7200"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz7200succfun,null,null,null);
   }
    
}

function tz2(nump2){
   var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump2-1); 
   if(aa.get("cmd")=="7102"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz2succfun,null,null,null);
   }else if(aa.get("cmd")=="7104"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz2succfun,null,null,null);
   }else if(aa.get("cmd")=="7106"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz2succfun,null,null,null);
   }else if(aa.get("cmd")=="7200"){
      getaac001(aa.get("aaz308"),aa.get("cmd"),aa.get("aga001"),tz2succfun,null,null,null);
   }
    
}

function tz2succfun(response){
   var tabs=top.main.tabs;
   var aid="4028c7be16f518780116f51fe87f0006"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+response.data.aac001+"",true,"");
}

function tz7102succfun(response){
   
   //var tabs=top.main.tabs;
   //var aid="6c8202575cf1738a42fd59dabcbb36ec"; //模块编码，非子系统编码 	   
   //var tab=tabs.getItem(aid);
   //if (tab){tabs.remove(tab);}
   //odin.loadPageInTab("6c8202575cf1738a42fd59dabcbb36ec","/pages/accoutmgmt/zhuanylianxihan/OpenzhuanylianxihanAction.do?aac001="+response.data.aac001+"&aaz308="+response.data.aaz308+"",true,"");
   
   var tabs=top.main.tabs;
   var aid="3964bc450b95d9461a291612d717ad37"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("3964bc450b95d9461a291612d717ad37","/pages/xianshangylzy/zhuanylianxihan/OpenzhuanylianxihanAction.do?aac001="+response.data.aac001+"&aga001="+response.data.aga001+"",true,"");
   
   
}

function tz7104succfun(response){
   checkPersonMedicalInsureState(response.data.aac001,response.data.aga001,checkStateSuccess,null);	
   
}

function checkStateSuccess(response){
    //alert(response.data.aac001);
	if(response.data.aac001=="zz"){
  	   var tabs=top.main.tabs;
	   var aid="58ac0e302a7fbf661b646d159e5d7037"; //模块编码，非子系统编码 	   
	   var tab=tabs.getItem(aid);
	   if (tab){tabs.remove(tab);}
	   odin.loadPageInTab("58ac0e302a7fbf661b646d159e5d7037","/pages/xianshangylzy/medtransoutapply/OpenMedTransOutApplyAction.do?qlsxbh="+response.data.aga001+"",true,"");
	}else{
		 var tabs=top.main.tabs;
  		 var aid="122800f1a49433cd237dbb5e78f97a6b"; //模块编码，非子系统编码 	   
  		 var tab=tabs.getItem(aid);
   		 if (tab){tabs.remove(tab);}
  		 odin.loadPageInTab("122800f1a49433cd237dbb5e78f97a6b","/pages/xianshangylzy/terminatereg/OpenendinsureAction.do?qlsxbh="+response.data.aga001+"",true,"");
	}
}

function tz7106succfun(response){
   var tabs=top.main.tabs;
   var aid="4477a697186a31d461adc06b9ba3cd29"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4477a697186a31d461adc06b9ba3cd29","/pages/xianshangylzy/ybzr/OpenylydzrshAction.do?aac001="+response.data.aac001+"&aga001="+response.data.aga001+"",true,"");
}

function tz7200succfun(response){
   
   var tabs=top.main.tabs;
   if(response.data.aae140=="20"){
     var aid="1E10BD846051E3D345F2C9451485E79A"; //模块编码，非子系统编码
     var tab=tabs.getItem(aid);
    if (tab){tabs.remove(tab);}
    odin.loadPageInTab("1E10BD846051E3D345F2C9451485E79A","/pages/medicalmgmt/businesshandling/OpenExpenseEntryAction.do?aac001="+response.data.aac001+"&aaz308="+response.data.aaz308+"&aae140="+response.data.aae140+"&akc190="+response.data.akc190+"",true,"");
   } else if(response.data.aae140=="25"){
     var aid="AD3C55DFE1A8B0130F958E8AC62FA7A6"; //模块编码，非子系统编码
    var tab=tabs.getItem(aid);
    if (tab){tabs.remove(tab);}
    odin.loadPageInTab("AD3C55DFE1A8B0130F958E8AC62FA7A6","/pages/medicalmgmt/businesshandling/OpenExpenseEntryAction.do?aac001="+response.data.aac001+"&aaz308="+response.data.aaz308+"&aae140="+response.data.aae140+"&akc190="+response.data.akc190+"",true,"");
   }
}

function downsucc(response){
  if(response.data.ret<0){
     alert(response.data.msg);
  }else{
     alert("下载成功");
     query();
  }
  
}

function back(nump3){
	return "<input type='button' value='退回' onclick='sendback("+nump3+")'/>"
}

function sendback(nump3){
	var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump3-1);
	if(aa.get("cmd")!="7200"){
		alert("非零星报销业务不允许进行退回操作!");
		return;
	}
	SendBack(aa.get("aaz308"),aa.get("aab301"),sendbacksucc,null,null,null);
}

function sendbacksucc(){
     alert("退回成功");
     query();
}
 
function compute(){}

function save(){}

