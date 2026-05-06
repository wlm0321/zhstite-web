function clear(){
		odin.reset();
	}    
function doPrint(){
		window.print();
	}	  
function query(){
   var jyhaaa = document.all.jyhaaa.value;
   var projid = document.all.projid.value;
   var sfzhm = document.all.sfzhm.value; 
   var aab301 = document.all.aab301.value;
   /*
   var sql1="select rownum nump ,rownum nump1 ,rownum nump2 ,a.* from (select cmd,c.mattercode,c.projid,c.aae036,c.aaz308,f.aab301,d.aac003,d.aae135 from task_jx c,ac01 d,ac20 e,ae10 f " +
   		" where c.aac003 = d.aac003(+) and c.aae135=d.aae135(+) and d.aac001=e.aac001(+) and e.aae140(+) in ('20','25') and e.aaz001=f.aaz001(+) ";
    if(jyhaaa!=""){
      sql1+=" and cmd="+jyhaaa;
   }
   if(projid!=""){
      sql1+=" and c.projid= '"+projid+"'";
   }
   if(sfzhm!=""){
      sql1+=" and d.aae135= '"+sfzhm+"'";
   }
   if(aab301 !=null && aab301 != ""){
   	sql1 += " and c.aab301 = '"+aab301+"' ";
   }*/
   var sql1 = "Select rownum nump ,rownum nump1 ,g.projid projida ,g.* From (Select t.* From (Select Cmd,c.Mattercode,c.Projid,c.aae036,c.Aaz308,d.Aac003,d.Aae135,d.Aac001, " +
   		" Case When (Select Count(1) From v_Ac20 a, Ae10 b Where a.Aaz001 = b.Aaz001 And a.Aac001 = d.Aac001 " +
   		" And a.Aae140 In ('20', '25') And Substr(a.Aae030, 1, 6) <= To_Char(sysdate, 'yyyymm') And To_Char(sysdate, 'yyyymm') <= Substr(Nvl(a.Aae031, 99999999), 1, 6)) > 0 Then "+
	    " Case When (Select Count(1) From v_Ac20 a, Ae10 b Where a.Aaz001 = b.Aaz001 And a.Aac001 = d.Aac001  And a.Aae140 = '20'  " +
	    " And Substr(a.Aae030, 1, 6) <=  To_Char(sysdate, 'yyyymm')  And To_Char(sysdate, 'yyyymm') <= Substr(Nvl(a.Aae031, 99999999), 1, 6)) > 0 " +
	    " Then (Select b.Aab301 From v_Ac20 a, Ae10 b Where a.Aaz001 = b.Aaz001 And a.Aac001 = d.Aac001 And a.Aae140 = '20' And " +
	    " Substr(a.Aae030, 1, 6) <= To_Char(sysdate, 'yyyymm')  And To_Char(sysdate, 'yyyymm') <= Substr(Nvl(a.Aae031, 99999999), 1, 6) " +
	    " And Aac031 = (Select Min(Aac031) From v_Ac20 e Where Aac001 = a.Aac001 And e.Aae140 = '20' And Substr(e.Aae030, 1, 6) <= To_Char(sysdate, 'yyyymm')  " +
	    " And To_Char(sysdate, 'yyyymm') <= Substr(Nvl(e.Aae031, 99999999), 1, 6))  And Rownum = 1) Else (Select b.Aab301  From v_Ac20 a, Ae10 b Where a.Aaz001 = b.Aaz001  " +
	    " And a.Aac001 = d.Aac001  And a.Aae140 = '25' And Substr(a.Aae030, 1, 6) <= To_Char(sysdate, 'yyyymm') And To_Char(sysdate, 'yyyymm') <= Substr(Nvl(a.Aae031, 99999999), 1, 6) " +
	    " And Rownum = 1) End Else  Null End Aab301 "+
	    " From Task_Jx c, Ac01 d Where c.Aac003 = d.Aac003(+) And c.Aae135 = d.Aae135(+)) t where 1=1 ";
   if(jyhaaa!=""){
      sql1+=" and t.cmd="+jyhaaa;
   }
   if(projid!=""){
      sql1+=" and t.projid= '"+projid+"'";
   }
   if(sfzhm!=""){
      sql1+=" and t.aae135= '"+sfzhm+"'";
   }
   if(aab301 !=null && aab301 != ""){
   	sql1 += " and t.aab301 = '"+aab301+"' ";
   }
   sql1+="   order by t.aae036 desc )g ";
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

function tiaozhuan(nump){
//aac001,eie001,aaz002,aic162,eic071,'材料' onclick='tz("+nump1+")'/>"
return "<input type='button' value='材料' onclick='tz("+nump+")'/>"
}

function down(nump){
	
	var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump-1); 
	downjy(aa.get("aaz308"),aa.get("cmd"),downsucc,null,null,null);
}

function tz(nump){
	alert(nump);
	var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump-1); 
	var projid = aa.get("projid");
    var rs=window.showModalDialog(contextPath+"/pages/task/tasktodo/taskimg.jsp?projid="+projid,null,"help:no;status:no;dialogWidth:80;dialogHeight:60");
    
}

function openToStop(feiyong,params,record,rowIndex){
		var row= rowIndex;
		var aaz308=record.data.aaz308;  
        return	"<a href='javascript:showDetail("+aaz308+")'>材料明细</a>";			
	}
function showDetail(aaz308){ 
     if(aaz308!=null&&aaz308!=""){
          var sql=" Select  c.projid From Ba_File a, Ba_Content b, Task_Jx c Where a.Content = b.Contentid And a.Projid = c.Projid  And a.Filetype In ('JPG', 'PNG', 'GIF', 'JPEG', 'BMP')  And c.Aaz308 = '"+aaz308+"'";
          var params = {};
            params.querySQL = sql;
            params.sqlType = "SQL";
            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
            var data = odin.ext.decode(req.responseText).data.data; 
        	if(data!=null&&data.length>0){
            	var rs=window.showModalDialog(contextPath+"/pages/task/tasktodo/taskimg.jsp?aaz308="+aaz308,null,"help:no;status:no;dialogWidth:80;dialogHeight:60");
    		}else{
    			alert("该笔申报没有明细材料信息!"); 
    		} 
    	 
         }
     
	}


function tz3(nump1){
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
   var tabs=top.main.tabs;
   var aid="4028c7be16f518780116f51fe87f0006"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+response.data.aac001+"",true,"");
    
}

function tz2succfun(response){
   var tabs=top.main.tabs;
   var aid="4028c7be16f518780116f51fe87f0006"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+response.data.aac001+"",true,"");
}

function tz7102succfun(response){
   
   var tabs=top.main.tabs;
   var aid="6c8202575cf1738a42fd59dabcbb36ec"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("6c8202575cf1738a42fd59dabcbb36ec","/pages/accoutmgmt/zhuanylianxihan/OpenzhuanylianxihanAction.do?aac001="+response.data.aac001+"&aaz308="+response.data.aaz308+"",true,"");
}

function tz7104succfun(response){
   
   var tabs=top.main.tabs;
   var aid="4028c7be170fd54801170ff277ea0003"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c7be170fd54801170ff277ea0003","/pages/accoutmgmt/medtransoutapply/OpenMedTransOutApplyAction.do?aac001="+response.data.aac001+"&aaz308="+response.data.aaz308+"",true,"");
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
 
function compute(){}

function save(){}


