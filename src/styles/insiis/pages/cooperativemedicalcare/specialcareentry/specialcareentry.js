    
function query(){
	
}

function compute(){
	
}
	function clear(){ 
		odin.reset();
	}

	//////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("18");
//		alert(1)
 		var acn5Store=Ext.getCmp("acn5").store;
  		var acn5Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			acn5Data[i]=new Ext.data.Record({}); 
	            acn5Data[i].data.check=true;
	            acn5Data[i].data.num=gridData[i][0];//序号
	            //区
	            var aab301=gridData[i][1];
	            if(aab301){
	            	//acn5Data[i].data.eab009=eab009.replace(/\s|\-/g, "");
	            	acn5Data[i].data.aab301=aab301;
	            }
	            //镇街道
	            var eab009=gridData[i][2];
	            if(eab009){
	            	//acn5Data[i].data.eab009=eab009.replace(/\s|\-/g, "");
	            	acn5Data[i].data.eab009=eab009;
	            }
	            //村社区
	            var eab030=gridData[i][3];
	            if(eab030){
	            	//acn5Data[i].data.eab009=eab009.replace(/\s|\-/g, "");
	            	acn5Data[i].data.eab030=eab030;
	            }
				//姓名
	           	var aac003=gridData[i][4];
	           	if(aac003){
	           		//acn5Data[i].data.aac003=aac003.replace(/\s|\-/g, "");
	           		acn5Data[i].data.aac003=aac003;
	           	}
	           	//性别
	           	var aac004=gridData[i][5];
	           	if(aac004){
	           		//acn5Data[i].data.aac004=aac004.replace(/\s|\-/g, "");
	           		acn5Data[i].data.aac004=aac004;
	           	}
	           	//身份证
	           	var aae135=gridData[i][6];
	           	if(aae135){
	           		//acn5Data[i].data.aae135=aae135.replace(/\s|\-/g, "");
	           		acn5Data[i].data.aae135=aae135;
	           	}
	  			acn5Data[i].data.aae006=gridData[i][7];//家庭地址	
	  			acn5Data[i].data.eac139=gridData[i][8];//属别	
	  			acn5Data[i].data.eac140=gridData[i][9];//属于时期	
	  			acn5Data[i].data.eac141=gridData[i][10];//残疾等级	
	  			acn5Data[i].data.eac142=gridData[i][11];//残疾类别	
	  			acn5Data[i].data.eac143=gridData[i][12];//户口类别
	  			acn5Data[i].data.eac144=gridData[i][13];//10%的门诊费（元/年）
	  			acn5Data[i].data.eac146=gridData[i][14];//优抚补助比例
	  			acn5Data[i].data.aae030=gridData[i][15];//开始时间
	  			acn5Data[i].data.aae031=gridData[i][16];//结束时间
	  			acn5Data[i].data.aae013=gridData[i][17];//备注
	  			
	  		}  		
	  		acn5Store.removeAll();
	  		acn5Store.add(acn5Data); 
        }
        odin.getGridJsonData("acn5"); 
        var acn5Data=document.all.acn5Data.value;
        checkInsureInfo(acn5Data,document.all.aae030.value,checkInsureInfoSuccess,null);  
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkInsureInfoSuccess(response){
	 	var acn5Store=Ext.getCmp("acn5").store;
  		var acn5Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			acn5Data[i] = new Ext.data.Record(response.data[i]);
 			acn5Data[i].data.num=acn5Store.data.itemAt(i).get('num');//序号

  		}  		
  		acn5Store.removeAll();
  		acn5Store.add(acn5Data);
		Ext.getCmp("panel0").collapse(true);
	 }
	 
	function save(){
		var acn5Store=Ext.getCmp("acn5").store;
     	if(acn5Store.data.length==0){
  			alert("没有录入的人，请不要点击保存");
  			return false;
  		}
  		odin.getGridJsonData("acn5");
     	odin.submit(document.specialcareentryForm,saveSuccess,null);
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	var acn5Store=Ext.getCmp("acn5").store;
  		var acn5Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			acn5Data[i] = new Ext.data.Record(response.data[i]);
 			acn5Data[i].data.num=acn5Store.data.itemAt(i).get('num');//序号
  		}  		
  		acn5Store.removeAll();
  		acn5Store.add(acn5Data); 
//	 	odin.reset();
	}

