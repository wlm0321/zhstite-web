    
function query(){
	
}

function compute(){
	
}
	function clear(){
		odin.reset();
	}

	//////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("12");
 		var hkm1Store=Ext.getCmp("hkm1").store;
  		var hkm1Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			hkm1Data[i]=new Ext.data.Record({}); 
	            hkm1Data[i].data.check=true;
	            hkm1Data[i].data.num=gridData[i][0];//序号
	            //hkm1Data[i].data.aac003=gridData[i][1].replace(/\s|\-/g, "");//姓名
	            //hkm1Data[i].data.aae135=gridData[i][2].replace(/\s|\-/g, "");//身份证
	            hkm1Data[i].data.aab301=gridData[i][1];//区
	            hkm1Data[i].data.eab009=gridData[i][2];//镇街道
	            hkm1Data[i].data.eab030=gridData[i][3];//村社区
	           	hkm1Data[i].data.aac003=gridData[i][4];//姓名
              	hkm1Data[i].data.aae135=gridData[i][5];//身份证
	  	    	hkm1Data[i].data.hkc326=gridData[i][6];//救助大类
	  			hkm1Data[i].data.hkc327=gridData[i][7];//救助小类		
	  			hkm1Data[i].data.hkc329=gridData[i][8];//救助比例	
	  			hkm1Data[i].data.eka014=gridData[i][9];//医保支付类型：民政09，残联13
	  			hkm1Data[i].data.aae030=gridData[i][10];//开始时间
	  			hkm1Data[i].data.aae031=gridData[i][11];//结束时间
	  		}  		
	  		hkm1Store.removeAll();
	  		hkm1Store.add(hkm1Data); 
        }
        odin.getGridJsonData("hkm1"); 
        var hkm1Data=document.all.hkm1Data.value;
        checkInsureInfo(hkm1Data,document.all.aae030.value,checkInsureInfoSuccess,null);  
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkInsureInfoSuccess(response){
	 	var hkm1Store=Ext.getCmp("hkm1").store;
  		var hkm1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			hkm1Data[i] = new Ext.data.Record(response.data[i]);
 			hkm1Data[i].data.num=hkm1Store.data.itemAt(i).get('num');//序号
  			
  		}  		
  		hkm1Store.removeAll();
  		hkm1Store.add(hkm1Data); 	
  		Ext.getCmp("panel0").collapse(true);	
	 }
	 
	function save(){
		var hkm1Store=Ext.getCmp("hkm1").store;
     	if(hkm1Store.data.length==0){
  			alert("没有录入的人，请不要点击保存");
  			return false;
  		}
  		odin.getGridJsonData("hkm1");
     	odin.submit(document.civilthreenoorholderForm,saveSuccess,null);
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	var hkm1Store=Ext.getCmp("hkm1").store;
  		var hkm1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			hkm1Data[i] = new Ext.data.Record(response.data[i]);
 			hkm1Data[i].data.num=hkm1Store.data.itemAt(i).get('num');//序号
  		}  		
  		hkm1Store.removeAll();
  		hkm1Store.add(hkm1Data); 
//	 	odin.reset();
	}

