/**
 * 照片维护模块
 * @author 周兆巍
 *
 */
 
  	//////////////////清屏////////////////////////
  	function clear(){
  	    odin.reSet();
    }	
    
    ////////////////////获取人员社保照片信息////////////////////////
    var aac001=null
    function findPhoto(response){
        aac001=response.aac001;
        document.all.aac001.value=aac001;
        document.all('pic1').src="";
        document.all('pic1').src="";
        document.all('pic2').src="";
        document.all('pic3').src="";
        document.all('pic4').src="";
        document.all('pic5').src="";
        document.all.check1.checked=false;
        document.all.check2.checked=false;
        document.all.check3.checked=false;
        document.all.check4.checked=false;
        document.all.check5.checked=false;
        document.getElementById('id1').innerText='';
        document.getElementById('id2').innerText='';
        document.getElementById('id3').innerText='';
        document.getElementById('id4').innerText='';
        document.getElementById('id5').innerText='';
    	findPersonPhotoInfoFromCzrkxp(aac001,findPersonPhotoInfoFromCzrkxpSuccess,failFun,true,true);
    }
    
    function findPersonPhotoInfoFromCzrkxpSuccess(response){
  		var photoStore=Ext.getCmp("photoinfo").store;
  		var photoData=new Array(response.data.length);
  		
  		var j=1;
  		for(var i=0;i<response.data.length;i++){
  			photoData[i]=new Ext.data.Record({});
  			document.all('check'+''+j).checked="checked";
  			document.getElementById('id'+''+j).innerText=response.data[i].czrkxpid;
  			for(var m=0;m<101000;m++){
  				if(m==100999){
  					document.all('pic'+''+j).src=contextPath+"/com/insigma/siis/local/module/cardmgmt/photomaintenance/FindPersonPhotoInfoAction.do?method=findPersonPhotoInfo&&aac001="+aac001+"&index="+i;
  				}
  			}
  			photoData[i].data.check=true;
  			photoData[i].data.czrkxpid=response.data[i].czrkxpid;	
  			photoData[i].data.czrkxxtqsj=response.data[i].czrkxxtqsj;	
  			photoData[i].data.czrk2dxpbj=response.data[i].czrk2dxpbj;	
            photoData[i].data.picturehref="点击链接";	
            j++;           
  		}  		
  		photoStore.removeAll();
  		photoStore.add(photoData);    
    } 
    
    function failFun(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    
    function changeCheck1(){ 
    	var id=document.getElementById('id1').innerText;
    	var check1=false;
    	if(document.all.check1.checked==false){
    		check1=false;
    	}else{
    		check1=true;
    	}  	
    	var Store = odin.ext.getCmp('photoinfo').store;  
    	for(var i=0;i<Store.data.length;i++){
    		if(id==Store.data.itemAt(i).get('czrkxpid')){
    			Store.getAt(i).set("check",check1);
    		}
  		}  
    }
    function changeCheck2(){ 
    	var id=document.getElementById('id2').innerText;
    	var check2=false;
    	if(document.all.check2.checked==false){
    		check2=false;
    	}else{
    		check2=true;
    	}  	
    	var Store = odin.ext.getCmp('photoinfo').store;  
    	for(var i=0;i<Store.data.length;i++){
    		if(id==Store.data.itemAt(i).get('czrkxpid')){
    			Store.getAt(i).set("check",check2);
    		}
  		}  
    }
    function changeCheck3(){ 
    	var id=document.getElementById('id3').innerText;
    	var check3=false;
    	if(document.all.check3.checked==false){
    		check3=false;
    	}else{
    		check3=true;
    	}  	
    	var Store = odin.ext.getCmp('photoinfo').store;  
    	for(var i=0;i<Store.data.length;i++){
    		if(id==Store.data.itemAt(i).get('czrkxpid')){
    			Store.getAt(i).set("check",check3);
    		}
  		}  
    }
    function changeCheck4(){ 
    	var id=document.getElementById('id4').innerText;
    	var check4=false;
    	if(document.all.check4.checked==false){
    		check4=false;
    	}else{
    		check4=true;
    	}  	
    	var Store = odin.ext.getCmp('photoinfo').store;  
    	for(var i=0;i<Store.data.length;i++){
    		if(id==Store.data.itemAt(i).get('czrkxpid')){
    			Store.getAt(i).set("check",check4);
    		}
  		}  
    }
    function changeCheck5(){ 
    	var id=document.getElementById('id5').innerText;
    	var check5=false;
    	if(document.all.check5.checked==false){
    		check5=false;
    	}else{
    		check5=true;
    	}  	
    	var Store = odin.ext.getCmp('photoinfo').store;  
    	for(var i=0;i<Store.data.length;i++){
    		if(id==Store.data.itemAt(i).get('czrkxpid')){
    			Store.getAt(i).set("check",check5);
    		}
  		}  
    }               
    ////////////////////保存////////////////////////
  	function save(){

  	    odin.ext.getCmp('photoinfo').stopEditing();
		odin.getGridJsonData("photoinfo");  
		var ab02Store=Ext.getCmp("photoinfo").store;
		document.all.photonum.value=ab02Store.data.length;
		var deletenum=0;
  		for(var i=0;i<ab02Store.data.length;i++){
  			if(ab02Store.data.itemAt(i).get('check')==false){
  				deletenum++;
  			}
  		} 
  		document.all.deletenum.value=deletenum;
		odin.submit(document.photoMaintenanceForm_photo,saveInfoSuccess,null); 
    }	
    ////////////////////////保存成功//////////////////////////
    function saveInfoSuccess(responses){
    	odin.alert("保存成功",doOther);
    }
    function query(){}
    
    function doOther(){
    	odin.reset();
    }
	
	function compute(){}    

