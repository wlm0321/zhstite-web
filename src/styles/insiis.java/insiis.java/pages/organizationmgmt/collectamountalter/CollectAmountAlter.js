/**
 * 单位征收人数修改
 * @author 周兆巍
 *
 */
    //////////////////////获取单位信息/////////////////////////////////
    function getOrgInfo(response){
    	document.all.eab001.value=response.data.eab001;
    	document.all.aaz001.value=response.data.aaz001;
    	var aaz001=response.data.aaz001;
    	if(aaz001!=""){
    		getOrgInsureInfo(aaz001,getOrgInsureInfoSuccess,getOrgInsureInfoFail,true,true);
    	}
    }
    ////////////////////获取单位参保信息回调成功/////////////////////////////
    function getOrgInsureInfoSuccess(response){
    	var ab02Store=Ext.getCmp('ab02').store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});		     
  			ab02Data[i].data.check=true;  		
  		    ab02Data[i].data.aae140=response.data[i].aae140;//险种类型
  		    ab02Data[i].data.aab033=response.data[i].aab033;//征收方式
  		    ab02Data[i].data.aaz289=response.data[i].aaz289;//征收费率
  		    ab02Data[i].data.aab453=response.data[i].aab453;//缴费周期
  		    ab02Data[i].data.eab023=response.data[i].eab023;//核定人数
  		    ab02Data[i].data.aaz040=response.data[i].aaz040;//单位参保情况ID
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);   	
    }
    ////////////////////获取单位参保信息回调失败/////////////////////////
    function getOrgInsureInfoFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
    	getOrgInfo(rs);
    }
    ///////////////////清屏//////////////////////////////
    function clear(){
    	odin.reset();
    }
    ////////////////////保存核定人数修改////////////////////////
    function save(){
    	odin.ext.getCmp('ab02').stopEditing(); 
    	odin.getGridJsonData("ab02");
    	odin.submit(document.collectAmountAlterForm_org,saveSuccess,saveFail)
    }
    function saveFail(response){
    	odin.showErrorMessage(response);
    	//odin.reset();
    }
    function saveSuccess(){
    	odin.alert("保存成功",doOther);
    }
    function doOther(btn)
    {   
    	odin.reset();
    } 
    function query(){}
    function compute(){}  
    
    ////////////////////控制变动日期格式////////////////////////
    function changeTime(obj){
    	var aae035=document.all.aae035.value;
        if(doChangeDate(obj,aae035)==false){
            document.all.aae035.value="";
        }
    }
    /////////////////修改核定人数/////////////////////////////
    function changeEab023(){
    	var ab02Store=Ext.getCmp('ab02').store;
  		var ab02Data=new Array();
  		for(var i=0;i<ab02Store.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});		     
  			ab02Data[i].data.check=true;  		
  		    ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');//险种类型
  		    ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');//征收方式
  		    ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');//征收费率
  		    ab02Data[i].data.aab453=ab02Store.data.itemAt(i).get('aab453');//缴费周期
  		    ab02Data[i].data.eab023=document.all.eab023.value;//核定人数
  		    ab02Data[i].data.aaz040=ab02Store.data.itemAt(i).get('aaz040');//单位参保情况ID
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);     	
    }  

