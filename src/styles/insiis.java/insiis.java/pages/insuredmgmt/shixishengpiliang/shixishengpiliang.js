 	/////////////////////////通过组织ID检索单位险种信息///////////////
     function getOrgInsureInfo(response){
        document.all.flag.value="0";
	    getab02Info(response.data.aaz001,getab02InfoSucc,null);
	    getBaseInfo(0,document.all.aaz001.value,getBaseInfoSucc,null);
     }
     function getBaseInfoSucc(response){
	document.all.aic020.value=response.data.aic020;
	document.all.aae035.value=response.data.aae035;
}
     function getab02InfoSucc(response){
	     var addStore = Ext.getCmp('list2').store;
	     if (response.data != null && response.data !='') {
		     var addData = Array(response.data.length);
			   for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.aab033 = response.data[i].aab033;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.eac086 = response.data[i].eac086;
				}
		 addStore.removeAll();
		 addStore.add(addData);
	}
}
function getOrgInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;	
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aaa027=response.data[i].aaa027;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.eac086=response.data[i].eac086;
			ab02Data[i].data.aae180_upper=response.data[i].aae180_upper;
			ab02Data[i].data.aae180_lower=response.data[i].aae180_lower;
			if(ab02Data[i].data.aae140 == "30"){
					
					aic020_upper=response.data[i].aae180_upper;
					aic020_lower=response.data[i].aae180_lower;
					//alert(aic020_upper+"--"+aic020_lower);
			}
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 
     } 
     
     ////////////////////检索单位险种信息回调失败/////////////////////////
     function getOrgInsureInfoFail(response){
     	odin.showErrorMessage(response);
     	odin.reset();
     }
     
     //////////////////////盘片导入//////////////////////////////
     function excuteExcel()
	 {
		var gridData=readExcel("9");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];
	           	ac01Data[i].data.aae135=gridData[i][1];
              	ac01Data[i].data.aac003=gridData[i][2];
	  	    	ac01Data[i].data.eac066=gridData[i][3];
	  	    	ac01Data[i].data.aac009=gridData[i][4];
	  	    	ac01Data[i].data.alerttime=gridData[i][5];
	  			ac01Data[i].data.aae160=gridData[i][6];
	  			ac01Data[i].data.aac013=gridData[i][7];	
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        odin.getGridJsonData("ac01"); 
        var ac01Data=document.all.ac01Data.value;
        checkpiliang(ac01Data,null,document.all.aaz001.value,null,checkPersonBatchInsureSuccess,null);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
 			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
  			
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 function clear(){
	 	odin.reset();
	 }
	 
	 function save(){
	 	
		var gridItemStore = Ext.getCmp('list2').store;
		var saveData=new Array();
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}}
		if(j==1){
			var store = Ext.util.JSON.encode(saveData);//把数组打包成json
			document.all.list2data.value=store;
		}else{
			alert("请选择一个工伤险种");
			return false;
		}
		var gridItemStore1 = Ext.getCmp('ac01').store;
		var saveData1=new Array();
		var z=0;
		for(var i=0;i<gridItemStore1.data.length;i++){
			if(gridItemStore1.data.itemAt(i).get('check')==true){
				saveData1[z]={};
				for(k in gridItemStore1.data.itemAt(i).data){
					saveData1[z][k]=gridItemStore1.data.itemAt(i).data[k];
				}
				z++;
			}}
		if(z>=1){
			var store = Ext.util.JSON.encode(saveData1);//把数组打包成json
			document.all.aa01data.value=store;
		}else{
			alert("没有增加的人，请不要点击保存");
			return false;
		}
     	odin.submit(ShixishengpiliangFrom,saveSuccess,null);
	 }
	 
	 function saveSuccess(){
	 	alert("保存成功！");
	 	odin.reset();
	 }
	 
	 function query(){}
	 
	 function compute(){}

