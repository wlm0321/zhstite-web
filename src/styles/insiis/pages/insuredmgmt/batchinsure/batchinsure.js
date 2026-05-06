/**
 * 人员参保登记
 * @author 周兆巍
 *
 */
 
     //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
 
     /////////////////////////通过组织ID检索单位险种信息///////////////
     function getOrgInsureInfo(response){
        var aaz001=response.data.aaz001;
        var aae044=response.data.aae044;
        findOrgInsureInfo(aaz001,getOrgInsureInfoSuccess,getOrgInsureInfoFail);
        //document.all.aaz001.value=aaz001;
        document.all.aae044.value=aae044;
     }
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
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 
     } 
     ////////////////////检索单位险种信息回调失败/////////////////////////
     function getOrgInsureInfoFail(response){
     	odin.showErrorMessage(response);
     	odin.reset();
     }
     
     //////////////////////智能获取单位信息/////////////////////////////////
     function orgSearch(){
        var rs=OrgIntelligentSearch();
    	getOrgInsureInfo(rs);
     }     
     ///////////////////////过滤征缴费率////////////////////////
     function filterAaz289(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
        //alert(field);
        //var filter = "aaa105="+aae140+"";
	    if(field == 'aaz289'){
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }    
     }	
	 //////////////////根据变动类型过滤变动原因////////////////////
	 function filterAae160(){
	   var aac050=document.all.aac050.value;
	   var aae160="";
	   var filter = "";
	   switch (aac050){
        case "12" : aae160="121";
        break;
        case "13" : aae160="131";
        break; 
        case "14" : aae160="141";
        break;
        default :   aae160="111";
        }
       //alert(aae160);
       filter = "aaa102="+aae160+"";    
	   odin.loadDataForSelectStore('aae160','AAE160',null,filter);
	   odin.setSelectValue("aae160",aae160);
	 }
	 ////////////////////修改本次参保时间//////////////////////////
     function changeTime(obj)
     {
     	var opym=SysParam.opym;
  	    var aae035 = document.all.aae035.value;
    	if(controlDate(obj,aae035.length) == false){
    		document.all.aae035.value = "";
    		return;
    	}
        aae035=document.all.aae035.value;
  		aae035=aae035.substr(0,4)+aae035.substr(5,2);
  		if(parseInt(aae035)>parseInt(opym)){
	    	alert("变动日期不能大于业务期");
	    	document.all.aae035.value="";
	    	return false;
	    }
     }
     ////////////////////////修改补缴开始年月///////////////////////////
     function changeEaz036(){
     	var opym=SysParam.opym;
     	var eaz036=document.all.eaz036.value;
	    if(parseInt(eaz036)>parseInt(opym)){
	    	alert("补缴开始年月不能大于业务期");
	    	document.all.eaz036.value=opym;
	    	return false;
	    }    	
     }
     
     //////////////////////盘片导入//////////////////////////////
     function  excuteExcel()
	 {
		var gridData=readExcel("7");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			ac01Data[i-1]=new Ext.data.Record({}); 
	            ac01Data[i-1].data.check=true;
	            ac01Data[i-1].data.num=gridData[i][0];//序号
                ac01Data[i-1].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i-1].data.aae135=gridData[i][2];//身份证
	  			ac01Data[i-1].data.aac007=formatJsDate(gridData[i][3]);//参加工作日期
	  			ac01Data[i-1].data.aae030=formatJsDate(gridData[i][4]);//参保日期
	  			ac01Data[i-1].data.aae180=gridData[i][5];//缴费基数
	  			ac01Data[i-1].data.aac013=gridData[i][6];//用工性质		
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        odin.getGridJsonData("ac01"); 
        var ac01Data=document.all.ac01Data.value;
        checkPersonBatchInsure(ac01Data,checkPersonBatchInsureSuccess,failfun);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		var aae035=document.all.aae035.value;
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
            ac01Data[i].data.aac003=response.data[i].aac003;//姓名
  			ac01Data[i].data.aae135=response.data[i].aae135;//身份证
  			ac01Data[i].data.aae030=response.data[i].aae030;//参保日期
  			ac01Data[i].data.aac007=response.data[i].aac007;//参加工作日期
  			ac01Data[i].data.aac013=response.data[i].aac013;//用工性质
  			ac01Data[i].data.aae180=response.data[i].aae180;//参保身份
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 	odin.reset();
	 }
	 
	 ///////////////////变动时间付初值////////////////////////////
	 function insertAae035(){
	 	var aae035=SysParam.sysdate;
        var date=""+SysParam.opym;
        //var time=date.substr(0,4)+"-"+date.substr(4,2)+"-01";
	 	document.all.aae035.value=aae035;
	 	document.all.eaz036.value=date;
	 }
//	 ///////////////////获取缴费基数////////////////////////////////
//	 function getAae180(){
//	 	var aae180=document.all.aae180.value;
//	 	if(IsNumeric(aae180)==false){
//	 		alert("缴费基数必须输入数字");
//	 		document.all.aae180="";
//	 		return false;
//	 	}
//  		var ab02Store=Ext.getCmp("ab02").store;
//  		var ab02Data=new Array(ab02Store.data.length);
//  		for(var i=0;i<ab02Store.data.length;i++){
//  			ab02Data[i]=new Ext.data.Record({});
//  		    ab02Data[i].data.check=true;
//  			ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');	
//  			ab02Data[i].data.aae180=aae180;
//  			ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
//  			ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
//  		} 
//  		ab02Store.removeAll();
//  		ab02Store.add(ab02Data);	 	
//	 }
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
	 /////////////////保存人员批量增加////////////////////////////////
	 function save(){
	 	odin.ext.getCmp('ab02').stopEditing();
	 	odin.ext.getCmp('ac01').stopEditing();
	 	odin.getGridJsonData("ac01");
	 	odin.getGridJsonData("ab02");
	 	odin.msg="批量增加中.....";
	 	var ab02Store=Ext.getCmp("ab02").store;
  		for(var i=0;i<ab02Store.data.length;i++){
  			var check=ab02Store.data.itemAt(i).get('check');
  			var aae140=ab02Store.data.itemAt(i).get('aae140');
	        if(check==true&&aae140=="22"){
    	    	document.all.assistanceflag.value="1";
    	    }	
  		}
	 	odin.submit(document.batchInsureForm_ins,saveSuccess,failfun);
	 } 
	 var rs;
	 function saveSuccess(response){
	 	rs=response;
	 	odin.alert('保存成功',doOther); 
	 }
	 function doOther(){
	 	if(rs.data!=null&&rs.data!="null"&&rs.data!=""&&rs.data!="保存成功"){
	 	   alert(rs.data);
	 	}
	 	odin.reset();
	 }
	 
	 function query(){}
	 function compute(){}
	 
	  function checkBoxClick(rowIndex,colIndex,dataIndex,grid){

		var aae140=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
			var personStore=Ext.getCmp("ab02").store;
		if((aae140=="20" || aae140=="21")&&(check==true)){
			for(var i=0;i<personStore.data.length;i++){
				var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
				if(aae140_next=="21"||aae140_next=="20"){
					Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
				}
			}	
		}else if((aae140=="20" || aae140=="21")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="21"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}else if((aae140=="10" || aae140=="11")&&(check==true)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
					}
				}
		}else if((aae140=="10" || aae140=="11")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}
		
    }

