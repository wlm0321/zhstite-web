 
  /**     
 * 查询可分流的事件               
 * 分流:audit|                                                       
 */                                             
function query_old(){                
	var sql="select '查看:show' aaa,a.aac001,a.hkc001,b.aac003,b.aae135,c.hkc142,a.opseno,a.functionid,a.title,a.aae011,to_char(a.aae217,'yyyy-mm-dd') aae217,a.aae012,'退回:reback' bbb" +
			" from hk25 a,ac01 b,hk01 c where a.aac001=b.aac001 and a.hkc001=c.hkc001 and hkc313='0' and a.hkc312='1' and functionid='2e0968b5f07a3dd12571bb3238b414fb'";
//	odin.alert(sql);    
	//权限过滤         
//	alert(description);    
	if(description!=null&&description=="民政"){//判断是否为民政人员,是的启动日志权限过滤
		sql=sql+" and c.aab301 in  (select t.aaa102 from (select * from aa10 where aaa100 In ('AAB301') " +
				" and aae100 = '1' ) t start with  t.aaa102 In " +
				" (Select areaid From Sysuserarearef Where " +
				" userid ='"+userid+"') " +
				" connect by prior t.aaa102 = t.aaa105) ";  
	} 
//	odin.alert(sql);
//    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
    odin.loadGridData("grid",{querySQL:sql,sqlType:"SQL"}); 
}  
  
function query(){
	doSelect();  
}  
 
function doSelect(record){
	var aac001=-1;
	if(record!=null){
		aac001=record.aac001;
	} 
	takeHK25(aac001,takeSucc,takeFail);
}
  
//获取低保核对申请未审核信息   
function takeSucc(response){ 
	var list=response.data; 
	var grid=Ext.getCmp('grid').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		data[i].data.check=false; 
//		var d=response.data[i].aae217;
//		var d1= new Date(d.time);
		data[i].data.aaa='<a href=javascript:show('+response.data[i].hkc001+','+response.data[i].aac001+','+response.data[i].hkc142+');>查看</a>';
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.ekc001=response.data[i].ekc001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
		data[i].data.hkc142=response.data[i].hkc142;
		data[i].data.opseno=response.data[i].opseno;
		data[i].data.functionid=response.data[i].functionid;
		data[i].data.title=response.data[i].title;
		data[i].data.aae011=response.data[i].aae011;
		data[i].data.aae012=response.data[i].aae012;
//		data[i].data.aae217=d1.getYear()+"-"+(d1.getMonth()+1)+"-"+d1.getDate();
		data[i].data.aae217=response.data[i].aae217;
		data[i].data.bbb='<a href=javascript:reback('+response.data[i].hkc001+','+response.data[i].aac001+','+response.data[i].hkc142+');>退回</a>';
		data[i].data.hkc052="";
//		data[i].data.hkc037=response.data[i].hkc037;	
//		var hkc184=response.data[i].hkc184;
//		if(hkc184=='2'){
//			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+','+response.data[i].aac001+','+response.data[i].hkc142+');>退回修改</a>';
//		}else{
//			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+','+response.data[i].aac001+','+response.data[i].hkc142+');>审核</a>';
//		}
		
	}
	grid.removeAll();
	grid.add(data);
}

function takeFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

/**
 * 分流
 */
function audit(hkc001,aac001,hkc142){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	document.all.hkc001.value=record.get("hkc001");
	document.all.aac001.value=record.get("aac001");
	document.all.flag.value="0";
	document.all.aac003.value=record.get("aac003");
	document.all.aae135.value=record.get("aae135");
	document.all.hkc142.value=record.get("hkc142");
	//alert("121");
	odin.submit(FlowInfoForm,auditSucc,auditFail);
}

function show(hkc001,aac001,hkc142){
//	var grid=Ext.getCmp("grid");
//	var cell=grid.getSelectionModel().getSelectedCell();
//	var record=grid.store.getAt(cell[0]);
//	var hkc001=record.get("hkc001");
//	var aac001=record.get("aac001");
//	var aac003=record.get("aac003");
//	var aae135=record.get("aae135");
//	var hkc142=record.get("hkc142");
//	odin.alert("-"+hkc001+"-");
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/flowinfo/ApplyInfo.jsp?hkc001="+hkc001+"&aac001="+aac001+"&hkc142="+hkc142,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33");
//	odin.submit(FlowInfoForm,auditSucc,auditFail);
}

function reback(hkc001,aac001,hkc142){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	var hkc052=record.get("hkc052").replace(/(^\s*)|(\s*$)/g, "");
	if(hkc052==null||hkc052==''){
		alert("退回原因不能为空!");
		return;
	}
	document.all.hkc001.value=record.get("hkc001");
	document.all.aac001.value=record.get("aac001");
	document.all.aac003.value=record.get("aac003");
	document.all.aae135.value=record.get("aae135");
	document.all.hkc142.value=record.get("hkc142");
	document.all.hkc052.value=hkc052;
	document.all.flag.value="9";
	if(confirm("是否确定退回<"+document.all.aac003.value+">的业务?\n身份证号码:"+document.all.aae135.value+"\n确定退回点 “确定”")){
//		alert("|"+document.all.hkc052.value+"|");
		odin.submit(FlowInfoForm,rebackSucc,rebackFail);
	}
}

function auditSucc(response){
	alert("分流成功！");
	odin.reset();
}
function auditFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function rebackSucc(response){
	alert("退回成功！");
//	var grid=Ext.getCmp("grid");
//	var store=grid.store;
//	store.reload();
    odin.reset();
}
function rebackFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

/**
 * 批量分流
 */
function batchaudit(){
	var benefitListStore=Ext.getCmp("grid").store;
	if(benefitListStore==null||benefitListStore.data==null||benefitListStore.data.length<=0){
		alert("不存在分流的数据！");
		return false;
	}
	var saveData = new Array(); 
 	var j=0;   
	for(var i=0;i<benefitListStore.data.length;i++){
		if(benefitListStore.data.itemAt(i).get('check')==true){  
			saveData[j]={};
			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  		saveData[j].hkc001=benefitListStore.data.itemAt(i).get('hkc001');
	  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
	  		saveData[j].hkc142=benefitListStore.data.itemAt(i).get('hkc142');
	  		saveData[j].flag="0";
	  		j++;
		}
			
	}	
	if(parseInt(j)<=0){
		alert("不存在分流的数据！");
		return false;
	}
	var gridJsonStr = Ext.util.JSON.encode(saveData);
    document.all.infoList.value = gridJsonStr;
    document.all.flag.value="2";
    odin.submit(FlowInfoForm,auditSucc,auditFail);
}

/**
 * 超级链接处理  用|分隔各个功能  用：分隔功能名称和调用的js行数方法
 */
function changeToUrl(value, params, record,rowIndex,colIndex,ds){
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

function Openiman(openiman,params,record,rowIndex){
		//alert(1);
	//var opseno = record.data.opseno;
	var fla='业务影像';
	//opseno='K1007500002368';
	
	//var opseno = record.data.openiman;
	var opseno = record.data.ekc001;
//	if(MDParam.param2!='K10075'){
//		fla = ""
//	}
	return "<a href='javascript:showimanDetail("+opseno+")'>"+fla+"</a>";
}    

function showimanDetail(opseno){
	var rs = window.showModalDialog(contextPath+"/pages/yewuyingxiang/imagelist/ImageList.jsp?opseno="+opseno+"&aaa121='K10001'" +
			"&flag=0&acceptno='0'",null,"help:no;status:no;dialogWidth:37;dialogHeight:26");
}


