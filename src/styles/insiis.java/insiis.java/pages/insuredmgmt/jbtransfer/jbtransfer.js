/**
 * 养老基金的异地转入
 * @author 周兆巍
 */
 
 function setInfo2(response){
 	document.all.aaz001a.value=response.data.aaz001;
 //	alert(document.all.aaz001.value);
 }

    function checkPersonState(response){
        var aac001=response.aac001;
        var aac003=response.aac003;
        var eac001=response.eac001;
   		document.all.aac003.value=aac003;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=eac001;  
  		document.all.aae135.value=response.aae135;
  		var aac004=response.aac004;
  		var aac006=response.aac006;
  		document.all.aae080.value=SysParam.sysdate.format('Ymd');
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		getAaz159(aac001,"12",getAaz159Succ,null);
    } 
    function getAaz159Succ(respense){
    	document.all.aaz159.value=respense.data;
    }
	function save(){
		var gridItemStore=Ext.getCmp("accountin").store;
		var saveData=new Array(); 
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){			
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.saveDate.value=store;
    	if(saveData==""){
    		alert("请选择要保存的项目");
    	}
    	odin.submit(JBtransferForm,saveSucc,null)
	}
    var aae001;
    var aaz341;
    var aaz002
    function saveSucc(response){
    	alert("保存成功");
    	var aa=response.data.split(",");
    	aae001=aa[0];
    	aaz341=aa[1];
    	aaz002=aa[2];
	}
    	
    function saveFail(response){
        odin.showErrorMessage(response);
    }        
   
    /////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
	
   ///////////////////////添加缴费工资档案////////////
    function doAdd(){
    	var aae035=SysParam.sysdate;
		aae035=aae035.format('Ymd');
		var grid=Ext.getCmp('accountin').store;
		var aae001=2008;
		var grjf=0;
		var jtbz=0;
		var zfbt=0;
		var aae180=0;
		var lx=0;
		var lje=0;
		var aae013='';
		var aic102=0;
		var i=0;
		for(;i<grid.data.length;i++){
			if(grid.data.itemAt(i).get('aae001')>=aae001){
				aae001=grid.data.itemAt(i).get('aae001');
				grjf=grid.data.itemAt(i).get('grjf');
				aae180=grid.data.itemAt(i).get('aae180');
				jtbz=grid.data.itemAt(i).get('jtbz');
				zfbt=grid.data.itemAt(i).get('zfbt');
				lx=grid.data.itemAt(i).get('lx');
				lje=grid.data.itemAt(i).get('lje');
				aae036=grid.data.itemAt(i).get('aae013');
				aic102+=grid.data.itemAt(i).get('lje');
			}
		}
		if(grid.data.length!=0)
		aae001+=1;
		document.all.aic102.value=aic102;
		odin.addGridRowData('accountin',{aae001:aae001,aae180:aae180,grjf:grjf,jtbz:jtbz,zfbt:zfbt,lx:lx,lje:lje,aae013:aae013,aae079:aae035});  	
		//grjf:grjf,//			    
    }



			
    /////////////////////减少一行工资档案////////////////////////////////////////
    function doCancel(){
    	var grid=Ext.getCmp('accountin').store;
		var records = grid.data.length;
		var count = records;
		if(count>=1){
			if(grid.data.itemAt(count-1).get('aae079')!=""||grid.data.itemAt(count-1).get('aae041')!=""||
			grid.data.itemAt(count-1).get('aae042')!=""||grid.data.itemAt(count-1).get('aae180')!=""){
				odin.confirm('是否删除最后一行？',showResult2,'提示');
			}else{
				showResult2("ok");
			}
		}
    }  
    
  
    
	showResult2 = function(btn){
		if(btn=="ok"){     
	    	var grid=Ext.getCmp('accountin').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	}
	

	/////////////////////////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
	}	
	
	////////////////////清屏//////////////////////////////
	function clear(){
		odin.reset();
	}
	
	function query(){}
  	
    
	function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color: rgb(180, 200, 220);'>请编辑</div>";
		}else{
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>";    			
			return value;
		}
	}	 
	  
	
  

        ///////////////////获取历史社保机构信息///////////////////////// 
    function getSIMsg(){
    	var aac079=document.all.aac079.value;//对方社保机构邮编
    	if(aac079!=""){
		    if(IsNumeric(aac079)==false)
			{
			  alert("对方邮编必须输入数字！");
			  document.all.aac079.value="";
			  return false;
			} 
			if(aac079.length<6){
			  alert("对方邮编必须输入6位的数字！");
			  return false;
			}	    
			getSIInfo(aac079,getSIInfoSuess,null);       
        }
    }
    
    function computeAae080(){
    	var aae080=document.all.aae080_temp.value;
    	document.all.aae080.value=aae080
    }


