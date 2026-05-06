function getInfo(record,index){

	odin.setSelectValue("aae044",record.get('value'))
	document.all.aaz107.value=record.get('key');
	var aaz107=document.all.aaz107.value;
	checkDrug(aaz107,checkDrugsucc,null)
		}
function checkDrugsucc(response){
	if(response.data!=null){
			var gridbStore=Ext.getCmp("grid1").store;
	  		var gridbData=new Array();
	  		for(var i=0;i<response.data.length;i++){
	  			gridbData[i]=new Ext.data.Record({});		
	            gridbData[i].data.ekb067=response.data[i].ekb067;	
	            gridbData[i].data.aae030=response.data[i].aae030;	
	            gridbData[i].data.aae031=response.data[i].aae031;	
	            gridbData[i].data.aaz107=response.data[i].aaz107;	
	            gridbData[i].data.aae0441=response.data[i].aae0441;	
	            gridbData[i].data.aaz231=response.data[i].aaz231;	
	          
	            
	  		} 
	  		gridbStore.removeAll();
	  		gridbStore.add(gridbData);
	}
	
}
function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		document.all.ekb067.value=ds.itemAt(rowIndex).get("ekb067");
		document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
	    var a=ds.itemAt(rowIndex).get("aae030");
	   document.all.aae030.value= a.substr(0,4)+"-"+a.substr(4,2)+"-"+a.substr(6,2);
	     var b=ds.itemAt(rowIndex).get("aae031");
	   document.all.aae031.value= b.substr(0,4)+"-"+b.substr(4,2)+"-"+b.substr(6,2);
	    var a=ds.itemAt(rowIndex).get("aae036");
	   document.all.aae036.value= a.substr(0,4)+"-"+a.substr(4,2)+"-"+a.substr(6,2);
	   odin.setSelectValue("aaz231",ds.itemAt(rowIndex).get("aaz231"));
	   
	       
      
	}
	    function doAae031(obj){
	doTime(obj);
	
	if(obj.value==""){
		return false;
	}
	var thisTime = obj.value.replace(/-/g,"");
	//alert(thisTime);
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
function save(){

	    if(document.all.aae030.value==""){
	     	alert("开始日期不能为空！");
		    return false;
	    }
	   
	   if(document.all.aae044.value==""){
	     	alert("就诊医院不能为空！");
		    return false;   
	    }
	    if(document.all.aaz107.value==""){
	     	alert("就诊医院不能为空！");
		    return false;   
	    }
	    odin.submit(document.all.drugagreementregForm,success,null);
}
function success(){
	alert("保存成功");
}


