//取得年度信息
	function query(){

	  	var eaa021 = document.all.eaa021.value;
	  	if(!eaa021){
	  		eaa021 =0;
	  	}
	  	getyear(eaa021,getAa18AllSuccess,null);
	}
   	function getAa18AllSuccess(response){
  		var aa03Store=Ext.getCmp("aa03").store;
  		var aa03Data=new Array(response.data.length);
        //alert(response.data.length);
        for(var i=0;i<response.data.length;i++){
  			aa03Data[i]=new Ext.data.Record({});
			aa03Data[i].data.aaz136=response.data[i][0];
  			aa03Data[i].data.aaz289=response.data[i][1];
  			aa03Data[i].data.aac013=response.data[i][2];
  			aa03Data[i].data.eaa021=response.data[i][3];
  			aa03Data[i].data.eaa022=response.data[i][4];
  			aa03Data[i].data.eaa023=response.data[i][5];
  			aa03Data[i].data.eaa024=response.data[i][6];
  			aa03Data[i].data.eaa025=response.data[i][7];
  			aa03Data[i].data.aic020=response.data[i][8];

  		}
  		aa03Store.removeAll();
  		aa03Store.add(aa03Data);
  	}  
   //双击显示	  		
   function doRowDClick(grid,rowIndex,event){
	ds=grid.store.data;
	document.all.aaz136.value=ds.itemAt(rowIndex).get("aaz136");
	odin.setSelectValue("aaz289",ds.itemAt(rowIndex).get("aaz289"));
	odin.setSelectValue("aac013",ds.itemAt(rowIndex).get("aac013"));
//	document.all.aaz289.value=ds.itemAt(rowIndex).get("aaz289");
//	document.all.aac013.value=ds.itemAt(rowIndex).get("aac013");
	document.all.eaa021.value=ds.itemAt(rowIndex).get("eaa021");
	document.all.eaa022.value=ds.itemAt(rowIndex).get("eaa022");
	document.all.eaa023.value=ds.itemAt(rowIndex).get("eaa023");
	document.all.eaa024.value=ds.itemAt(rowIndex).get("eaa024");
	document.all.eaa025.value=ds.itemAt(rowIndex).get("eaa025");
	document.all.aic020.value=ds.itemAt(rowIndex).get("aic020");	  	
		} 
  	//保存
  	function save(){
  				var myDate = new Date(); 	
	if(!document.all.aaz289.value){alert("缴费档次不能为空");return false;}
	
	if(!document.all.aac013.value){alert("户籍性质不能为空");return false;}
	if(!document.all.eaa021.value){alert("所属年度不能为空");return false;}
if(myDate.getYear()>document.all.eaa021.value){
	alert("以前缴费基数不能修改");
	return false;
}
	if(!document.all.eaa022.value){alert("缴费年限补贴(1.5%)不能为空");return false;}
	if(!document.all.eaa023.value){alert("缴费补贴(1.5%)不能为空");return false;}
	if(!document.all.eaa024.value){alert("财政补贴统筹基金(2%)不能为空");return false;}
	if(!document.all.eaa025.value){alert("财政补贴(5%)不能为空");return false;}
	if(!document.all.aic020.value){alert("缴费基数不能为空");return false;}
  		
  		
  	  odin.submit(document.jbcashimportForm,doSuccess,null);
  	}	
  		function doSuccess(rm){
  		alert("保存成功!");
  		query();
  	}  
  	//清屏
  	function reset(){
  	  odin.reset();
  	}	
 


