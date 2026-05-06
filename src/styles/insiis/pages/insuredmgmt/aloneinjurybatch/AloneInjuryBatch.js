 	/////////////////////////通过组织ID检索单位险种信息///////////////
     function getOrgInsureInfo(response){
        var aaz001=response.data.aaz001;
        //var aae044=response.data.aae044;
        //alert("");
        findOrgInsInfo(aaz001,getOrgInsureInfoSuccess,getOrgInsureInfoFail);
        //document.all.aaz001.value=aaz001;
        //document.all.aae044.value=aae044;
     }
var aic020_upper=0;
var aic020_lower=0;     
     ////////////////////////检索单位险种信息回调成功//////////////////////////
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
     function  excuteExcel()
	 {
		var gridData=readExcel("7");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	           	ac01Data[i].data.aae135=gridData[i][1].replace(/\s|\-/g, "");//身份证
              	ac01Data[i].data.aac003=gridData[i][2].replace(/\s|\-/g, "");//姓名
	  	    	ac01Data[i].data.aac009=gridData[i][3];//户籍
	  			ac01Data[i].data.alerttime=gridData[i][4];//参保年月
	  			ac01Data[i].data.aic020=gridData[i][5];//缴费基数
	  			if(ac01Data[i].data.aic020 <=  aic020_lower){
	  				ac01Data[i].data.aic020 =  aic020_lower;
	  			}else if(ac01Data[i].data.aic020 >  aic020_upper){
	  				ac01Data[i].data.aic020 =  aic020_upper;
	  			}else{
	  				ac01Data[i].data.aic020=Math.round(ac01Data[i].data.aic020*1.0/10)*10;
	  			}
	  			ac01Data[i].data.aac013=gridData[i][6];//用工性质			
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        odin.getGridJsonData("ac01"); 
        var ac01Data=document.all.ac01Data.value;
        checkPersonBatchInsureInfo(ac01Data,null,document.all.aaz001.value,null,checkPersonBatchInsureSuccess,null);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
 			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
  			if(response.data[i].aic020=='' || response.data[i].aic020==null){
  				ac01Data[i].data.aic020="0";
  			}else{
  				ac01Data[i].data.aic020=response.data[i].aic020;//缴费基数
  			}

  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 function clear(){
	 	odin.reset();
	 }
	 
	 function save(){
	 	document.all.aae030.value =document.all.aae030_str.value;	
     	
     	var aa=false
     	var ab02Store=Ext.getCmp("ab02").store;
  		if(ab02Store.data.length==0){
  			alert("没有增加的险种，请不要点击保存");
  			return false;
  		}
     	for(i=0;i<ab02Store.data.length; i++){
			if(ab02Store.data.itemAt(i).get("check")!=null && ab02Store.data.itemAt(i).get("check")!=false && ab02Store.data.itemAt(i).get("check")!="0"){
				aa=true;
				break;
			}
		}
		if(aa==false){
			alert("没有增加的险种，请不要点击保存");
  			return false;
		}
		var ac01Store=Ext.getCmp("ac01").store;
     	if(ac01Store.data.length==0){
  			alert("没有增加的人，请不要点击保存");
  			return false;
  		}
  		odin.getGridJsonData("ac01");
     	odin.getGridJsonData("ab02");
     	odin.submit(document.aloneinjurybatchForm,saveSuccess,null);
	 }
	 
	 function saveSuccess(){
	 	alert("保存成功！");
	 	odin.reset();
	 }
	 
	 function query(){}
	 
	 function compute(){}

