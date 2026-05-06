function save(){
	
	
	
		odin.ext.getCmp('grid').stopEditing(); 
      		odin.getGridJsonData("grid"); 
     	var gridstore=Ext.getCmp("grid").store;
   		if(gridstore.data.length==0){
  			alert("数据为空，不能保存");	
  			return false;
  		}
	 	odin.submit(document.all.RetirementForm,doSuccess,null);
	
}

 function doSuccess(){
 	alert("保存成功");
 	odin.reset();
 }

function query1(){

	query(checksuc,failfun,null)
}
function failfun(){
	odin.alert(response);
}
function checksuc(response){
	  	var gridItemStore=Ext.getCmp("grid").store;
  		var gridItemData=new Array(); 		
  		for(var i=0;i<response.data.length;i++){	
  			gridItemData[i]=new Ext.data.Record({});
 			gridItemData[i].data.check= true; 			
			gridItemData[i].data.aac001= response.data[i].aac001;
			gridItemData[i].data.eac001= response.data[i].eac001;
			gridItemData[i].data.aac003= response.data[i].aac003;
			gridItemData[i].data.aac004= response.data[i].aac004;
			gridItemData[i].data.aaz289= response.data[i].aaz289;
			gridItemData[i].data.ezd001= response.data[i].ezd001;
			gridItemData[i].data.aab001= response.data[i].aab001;
			gridItemData[i].data.aab004= response.data[i].aab004;
						gridItemData[i].data.aae135= response.data[i].aae135;
						gridItemData[i].data.aac006= response.data[i].aac006;
			
			gridItemData[i].data.age   = Math.ceil(response.data[i].age);
			gridItemData[i].data.flag  = response.data[i].flag  ;
  		}
  		gridItemStore.removeAll();
  		gridItemStore.add(gridItemData);
}



