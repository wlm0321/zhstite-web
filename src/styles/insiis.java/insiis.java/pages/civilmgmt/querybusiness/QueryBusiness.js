function query(){
	odin.loadPageGridWithQueryParams("grid",{});//odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001});
}


function changeToUrl(value, params, record,rowIndex,colIndex,ds){
	   //document.all.rowIndex.value=rowIndex;
	   //document.all.colIndex.value=colIndex;
	   if(value!=""&&value!=null){
	      if(value.indexOf("|")>-1){
	          var arrUrl = value.split("|");
	          var strUrl ="";
	          for(var i = 0; i < arrUrl.length; i++){
	          	   
	               if(arrUrl[i].indexOf(":")>-1){
	                    var arrEvent = arrUrl[i].split(":");       
	                    if(i==0){                       
	                       strUrl ="<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }else{
	                       strUrl = strUrl +"/"+ "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }   
	               }
	          }
	          //alert(strUrl);
	          return strUrl;
	      }else{
	      	 if(value.indexOf(":")>-1){
		      	  var arrEvent = value.split(":");    
		          return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	      	 }
	      }
	   }   
}

function showOriOpLog(opseno){
	var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
	
	var aid="orioplog";
	var atitle="界面还原";
	var tabs=top.main.tabs;
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);
}

function takerecord(){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}

function loginfo(){
	var record=takerecord();
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:25");
}

//查看村
function queryinfo(){
	var record=takerecord();
	showOriOpLog(record.get("opseno"));
}
//镇查看
function queryinfo_z(){
	var record=takerecord();
	showOriOpLog(record.get("opseno"));
}

//区查看
function queryinfo_q(){
	var record=takerecord();
	showOriOpLog(record.get("opseno"));
}

//提交
function auditinfo(){
	var record=takerecord();
	odin.loadPageInTab("2e0968b5f07a3dd12571bb3238b414fb","/pages/civilcheckmgmt/applyinfoaudit/OpenApplyInfoAuditAction.do?aac001="+record.get("aac001")+"",false,"");
}

//修改
function modifyinfo(){
	var record=takerecord();
	odin.loadPageInTab("5892bc5592160fc47221a52a0893765a","/pages/civilcheckmgmt/applyinfomodify/OpenApplyInfoModifyAction.do?aac001="+record.get("aac001")+"",true,"");
}

//分流信息
function flowinfo(){
	var record=takerecord();
	odin.loadPageInTab("6d08b47e354ade2512c25bd46888017c","/pages/civilcheckmgmt/flowinfo/OpenFlowInfoAction.do",true,"");
}

//确认单打印
function printinfo1(){
	var record=takerecord();
	odin.loadPageInTab("7847930d4b8e9dfc3fbfb4bb108d1ba7","/pages/civilcheckmgmt/querycheckinfo/OpenQueryCheckInfoAction.do",true,"");
}
//公示打印
function printinfo2(){
	var record=takerecord();
	odin.loadPageInTab("7847930d4b8e9dfc3fbfb4bb108d1ba7","/pages/civilcheckmgmt/querycheckinfo/OpenQueryCheckInfoAction.do",true,"");
}

function bidui(){
	var record=takerecord();
	odin.loadPageInTab("7847930d4b8e9dfc3fbfb4bb108d1ba7","/pages/civilcheckmgmt/querycheckinfo/OpenQueryCheckInfoAction.do",true,"");
}






