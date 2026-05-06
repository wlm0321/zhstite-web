function clear(){
	odin.reset();
}

function query(response){
	document.all.aac001.value=response.aac001;
	var aac001 = response.aac001;
	if(aac001 == null || aac001 == ""){
		alert("请先输入人员");
	}
	getInsureInfo(aac001,getInsureInfoSucc,null);
	getAccountInfo(aac001,getAccountInfoSucc,null);
}

function getInsureInfoSucc(response){
	document.all.aaz159.value = response.data;
}

function getAccountInfoSucc(response){
	var dataList=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
	var gridItemData=new Array(); 		
	for(var i=0;i<dataList.length;i++){	//显示列表
	  		gridItemData[i]=new Ext.data.Record({});
	  		gridItemData[i].data.aac001=dataList[i].aac001;
	  		gridItemData[i].data.aaz159=dataList[i].aaz159;
	  		gridItemData[i].data.aae001=dataList[i].aae001;
	  		gridItemData[i].data.aic080=dataList[i].aic080;
	  		gridItemData[i].data.aic079=dataList[i].aic079;
	  		gridItemData[i].data.xtbj=dataList[i].xtbj;
	  		gridItemData[i].data.xzqsf=dataList[i].xzqsf; 
	  		gridItemData[i].data.sjsf=dataList[i].sjsf;
	  		gridItemData[i].data.xzqcy=dataList[i].xzqcy;
	  		gridItemData[i].data.sjcy=dataList[i].sjcy;
	  		gridItemData[i].data.xghjfjs=Math.round(dataList[i].aic080,0);
	  		gridItemData[i].data.xghzfbj=dataList[i].xtbj;
	  		gridItemData[i].data.zcxz="";
	}
	gridItemStore.removeAll();
	gridItemStore.add(gridItemData);
	setcolor();
}
	

function setcolor(){
	var grid = odin.ext.getCmp('gridItem');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var xtbj  = grid.store.getAt(j).get('xtbj');	//系统本金
		var xzqcy = grid.store.getAt(j).get('xzqcy');	//秀洲区差异额
		var sjcy  = grid.store.getAt(j).get('sjcy');	//市级差异额
		//alert(xzqcy);
		if(xtbj == 0){
			xtbj = 1;
		}
		var xzqcybl = Math.round(xzqcy*100/xtbj,2);
		var sjcybl = Math.round(sjcy*100/xtbj,2);
		//alert(sjcy);
		if(xzqcybl>10 && sjcybl>10 ){
			if(xzqcybl <= sjcybl){
				grid.store.getAt(j).set('zcxz','2');
			}else{
				grid.store.getAt(j).set('zcxz','1');
			}
			view.addRowClass(j,'redbackgroundcolor');
			
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}	
	}
}

function compute(){
	var gridItemdata = odin.ext.getCmp('gridItem').store.data;
	for(var i = 0; i < gridItemdata.length; i++){
		var zcxz = gridItemdata.itemAt(i).get('zcxz');
		var aae001 = gridItemdata.itemAt(i).get('aae001');
		var aic079 = gridItemdata.itemAt(i).get('aic079');
		var xghjfjs = gridItemdata.itemAt(i).get('xghjfjs');
		
		if(zcxz != null && zcxz != ""){
			if(zcxz == '2'){	//秀洲区政策
				if(aae001 >=1993 && aae001 <= 1995){
					 gridItemdata.itemAt(i).set('xghzfbj',0);
				}
				else if(aae001 >=1996 && aae001 <= 1997){
					gridItemdata.itemAt(i).set('xghzfbj',aic079*5);
				}
				else if(aae001 >=1998 && aae001 <= 1999){
					gridItemdata.itemAt(i).set('xghzfbj',aic079*5*(1+4.5));
				}
				else if(aae001 == 2000){
					gridItemdata.itemAt(i).set('xghzfbj',(aic079 * 5 * (1 + 4.5) + xghjfjs * 0.11) / 2);
				}
				else if (aae001 > 2000){
					gridItemdata.itemAt(i).set('xghzfbj', xghjfjs * 0.11);
				}
			}
			else{	//市级政策
				//alert(xghjfjs);
				if(aae001 >=1993 && aae001 <= 1996){
					 gridItemdata.itemAt(i).set('xghzfbj',aic079*4);
				}
				else if(aae001 == 1997  ){
					gridItemdata.itemAt(i).set('xghzfbj',xghjfjs*0.02);
				}
				else if (aae001 >= 1998){
					gridItemdata.itemAt(i).set('xghzfbj', xghjfjs * 0.11);
				}
			}
		}
	}
}

function save(){

	odin.getGridJsonData("gridItem");
	
	odin.submit(document.oldaccountcheckform,saveSucc,null);
}
function saveSucc(response){
	odin.alert("保存成功！");
	odin.reset();
}



function addProject() 
{
	var aac001=document.all.aac001.value;
	odin.addGridRowData('gridItem',{aac001:document.all.aac001.value,
									aaz159:document.all.aaz159.value,
									aae001:"",
									aic080:"0",
									aic079:"",
									xtbj:"0",
									xzqsf:"0",
									sjsf:"0",
									xzqcy:"0",
									sjcy:"0",
									xghjfjs:"",
									zcxz:"",
									xghzfbj:""});

}

