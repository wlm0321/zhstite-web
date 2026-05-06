


function doSelect(record){
	var aac001=-1;
	if(record!=null){
		aac001=record.aac001;
	}
	takeHK25(aac001,takeSucc,takeFail);
}


function query(){
	doSelect();
}

function doReset(){
	odin.reset();
	return;
}

//获取低保核对申请未审核信息
function takeSucc(response){
	var list=response.data;
	var grid=Ext.getCmp('grid2').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		var d=response.data[i].aae217;
		var d1= new Date(d.time);
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.opseno=response.data[i].opseno;
		data[i].data.functionid=response.data[i].functionid;
		data[i].data.title=response.data[i].title;
		data[i].data.aae011=response.data[i].aae011;
		data[i].data.aae217=d1.getYear()+"-"+(d1.getMonth()+1)+"-"+d1.getDate();
		data[i].data.aae012=response.data[i].aae012;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
		data[i].data.hkc142=response.data[i].hkc142;
		data[i].data.aaa='生成:audit|查看：queryinfo';
		
	}
	grid.removeAll();
	grid.add(data);
}

function takeFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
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

function queryinfo(){
	
}

//点击审核
function audit(){
	var grid=Ext.getCmp("grid2");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	var hkc001=record.get("hkc001");
	var aac001=record.get("aac001");
	if(hkc001==null||hkc001==""){
		alert("不存在低保流水号！");
		return;
	}
	//alert(hkc001);
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/producereport/ProduceInfo.jsp?hkc001="+hkc001+"&aac001="+aac001,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33")
	//alert(rs.aac003);
	if(rs!=null){
		if(rs=="ok"){
			odin.billPrint("JX04010108"," ","hkc001 "+hkc001,true);
			odin.billPrint("JX04010109"," ","hkc001 "+hkc001,true);
			odin.billPrint("04010102"," ","hkc001 "+hkc001,true);
		}
	}
	odinReset(rs);
}

function odinReset(rs){
	var grid=Ext.getCmp("grid2");
	var store=grid.store;
	if(rs=="ok"){
		store.reload();
	}else{
		store.reload();
	}
}

