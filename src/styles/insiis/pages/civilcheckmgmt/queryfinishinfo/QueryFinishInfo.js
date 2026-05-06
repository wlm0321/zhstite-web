var arrayStore = new Array(); 

function clear(){
	odin.reset();
}

function query(){
	var sqlstr=""
	if(document.all.eae031.value=="" || document.all.eae031.value==null){
		sqlstr=" 1=1 ";
	}else{
		sqlstr=document.all.eae031.value;
	}
	//区
	if(document.all.aab301.value=="" || document.all.aab301.value==null){
		
	}else{
		sqlstr=sqlstr+" and hk01.aab301="+document.all.aab301.value;
	}
	//镇
	if(document.all.eab009.value=="" || document.all.eab009.value==null){
		
	}else{
		sqlstr=sqlstr+" and hk01.eab009="+document.all.eab009.value;
	}
	//村
	if(document.all.eab030.value=="" || document.all.eab030.value==null){
		
	}else{
		sqlstr=sqlstr+" and hk01.eab030="+document.all.eab030.value;
	}
	//申请类型
	if(document.all.hkc142.value=="" || document.all.hkc142.value==null){
		
	}else{
		sqlstr=sqlstr+" and hk20.hkc142="+document.all.hkc142.value;
	}
	//结果
	if(document.all.hkc184.value=="" || document.all.hkc184.value==null){
		
	}else{
		sqlstr=sqlstr+" and hk25.hkc313="+document.all.hkc184.value;
	}
	//流程阶段
	if(document.all.mzfcid.value=="" || document.all.mzfcid.value==null){
		
	}else{
		sqlstr=sqlstr+" and hk25.functionid='"+document.all.mzfcid.value+"'";
	}
	
	//开始时间
	if(document.all.aae217_a.value=="" || document.all.aae217_a.value==null){
		
	}else{
		sqlstr=sqlstr+" and to_char(hk25.aae217,'yyyymmdd')>=to_char(to_date('"+document.all.aae217_a.value+"','yyyy-mm-dd'),'yyyymmdd')";
	}
	//结束时间
	if(document.all.aae217_b.value=="" || document.all.aae217_b.value==null){
		
	}else{
		sqlstr=sqlstr+" and to_char(hk25.aae217,'yyyymmdd')<=to_char(to_date('"+document.all.aae217_b.value+"','yyyy-mm-dd'),'yyyymmdd')";
	}
//	alert(sqlstr);
	odin.loadPageGridWithQueryParams("grid",{sqlStr:sqlstr});
}

function changeRed(){
	var grid = odin.ext.getCmp('grid');
	var view  = grid.getView();
	//alert(grid.store.getCount());
	if(grid.store!=null&&grid.store.getCount()>0){
		for(var j=0;j<grid.store.getCount();j++){
			var c = grid.store.getAt(j).get('hkc184');
			
			if(c=="1"){
				alert(grid);
				view.getRow(j).style.backgroundColor='#FFFF00';
				//view.addRowClass(j,'redbackgroundcolor');
			}else{
				view.addRowClass(j,'whitebackgroundcolor');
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
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:28");
}

//查看
function queryinfo(){
	var record=takerecord();
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/queryfinishinfo/QueryEntryInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:50;dialogHeight:28");
}

//查看村
function queryinfo_c(){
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
	         // changeRed();
	          return strUrl;
	      }else{
	      	 if(value.indexOf(":")>-1){
		      	  var arrEvent = value.split(":");    
		      	  changeRed();
		          return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	      	 }
	      }
	   }   
	   //changeRed();
}
	   
	   /**
 * 打开条件设定，设定好条件直接查询
 */
function openSetFilter(){
//	var filter=document.all.filter.value;
//	var eae003=document.all.eae003.value;
//	if(eae003==null||eae003==""){
//		alert("请先选择【救助类别】！");
//		return false;
//	}
	var eae003="86";
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/queryfinishinfo/SetFilter.jsp?eae003="+eae003,arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
	
		//alert(rs);
	if(rs!=null){
		
		//if(rs.eae031!=null&&rs.eae031!=""){
		//	filter=filter+" and "+rs.eae031;
		//}
		document.all.eae031.value=rs.eae031;
		//queryList(filter);
		arrayStore = rs.listData;
		
		var oweStore=Ext.getCmp("list1").store;
  		var listData=new Array(arrayStore.length);	
  		for(i=0;i<arrayStore.length;i++){
            listData[i] = new Ext.data.Record({});
            listData[i].data.lbrackrt=arrayStore[i].data.lbrackrt;
	  		listData[i].data.field=arrayStore[i].data.field;
	  		listData[i].data.operator=arrayStore[i].data.operator;
	  		listData[i].data.value=arrayStore[i].data.value;
	  		listData[i].data.values=arrayStore[i].data.values;
	  		listData[i].data.rbracket=arrayStore[i].data.rbracket;
	  		listData[i].data.logic=arrayStore[i].data.logic;	
	  		listData[i].data.aaa100=arrayStore[i].data.aaa100;	
        }
      
		oweStore.removeAll();
  		oweStore.add(listData);	
  		alert(document.all.eae031.value);
	}
}
	
	function getEab009(){
		//odin.setSelectValue("eab009",null);
		//clearEab009();
		//odin.setSelectValue("eab030",null);
	 	//clearEab030();
	    var aab301=document.all.aab301.value;
	   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in(102,104,106,107,203) ",true);
   }

	function getEab030(){
		//odin.setSelectValue("eab030","");
		//clearEab030();
		var eab009=document.all.eab009.value;
		odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
	}

