/*
用于显示计算过程参数
*/
function display(iaa1Lst){
  	var griddataStore=Ext.getCmp("griddata").store;
  	var gridData=new Array();
  	for(var i=0;i<iaa1Lst.length;i++){
  		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.eia004=iaa1Lst[i].eia004;
 		gridData[i].data.eia005=iaa1Lst[i].eia005;
 		gridData[i].data.eia008=iaa1Lst[i].eia008;  			
  	}

	griddataStore.removeAll();
  	griddataStore.add(gridData);
}

