var jiaoyan=false;
var chaxun=false;
 function doQuery(){
	var aab030=document.all.aab030.value;
	var aab069_=document.all.aab069_.value;
	var aac147=document.all.aac147.value;
	var aab998=document.all.aab998.value;
	if(aab030==""&&aab998==""){
		alert("查询条件必须填写单位编号或税号");
		return;
	}
	
	
	getList(aab030,aab069_,aac147,aab998,succfun,null);
	//人员ID
	
}

function jyan(){
	if(!chaxun){
		alert("请先查询后 再点击校验");
		return;
	}
	odin.getGridJsonData("grid"); 
    var gridData=document.all.gridData.value;
    
   	
    checkpiliang(gridData,jyansuss,null);	
	
}

function jyansuss(response){
	var addStore = Ext.getCmp('grid').store;
	     if (response.data != null && response.data !='') {
		     var addData = Array(response.data.length);
			   for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check=response.data[i].check;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aac147 = response.data[i].aac147;
				addData[i].data.aab069 = response.data[i].aab069;
				addData[i].data.aae180 = response.data[i].aae180;
				addData[i].data.error  = response.data[i].beizhu;
				addData[i].data.aac001 = response.data[i].aac001;
				addData[i].data.aab001 = response.data[i].aab001;
				addData[i].data.aab030_ = response.data[i].aab030;
				}
		 addStore.removeAll();
		 addStore.add(addData);
		 }
		 jiaoyan=true;
		
}

function succfun(response){
	     var addStore = Ext.getCmp('grid').store;
	     addStore.removeAll();
	     if (response.data != null && response.data !='') {
		     var addData = Array(response.data.length);
			   for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check=false;
				addData[i].data.aac003 = response.data[i][0];
				addData[i].data.aac147 = response.data[i][1];
				addData[i].data.aab069 = response.data[i][2];
				addData[i].data.aae180 = response.data[i][3];
				addData[i].data.aac001 = response.data[i][4];
				addData[i].data.aab001 = response.data[i][5];
				addData[i].data.aab030_ = response.data[i][6];
				}
		 addStore.add(addData);
		}
		chaxun=true; 
}

function save(){
		if(!jiaoyan){
			alert("请点击校验后再保存")
			return;
		}
		var gridItemStore=Ext.getCmp("grid").store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					}
			j++;
		 }		 
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveData.value=store;
    	if(store==""){
    		alert("请选择要保存的项目");
    		return;
    	}
    	odin.submit(JgbrenyuantbForm,doSuccess,null)
    	
}
function doSuccess(response){
	alert(response.data);
	jiaoyan=false;
     chaxun=false;
	odin.reset();
	 
}
function clear(){
	odin.reset();
}

