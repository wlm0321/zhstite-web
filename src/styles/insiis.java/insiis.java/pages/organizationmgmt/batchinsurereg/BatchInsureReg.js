/**
 * 单位批量参保登记
 * @author 周兆巍
 */
    /////////////////获取地税接口单位基本信息////////////////////////
    function query(){
    	var aab020=document.all.aab020.value;
    	//getOrgInfoFormTaxInterface(aab020,getOrgInfoFormTaxInterfaceSuccess,null,true,true);
    }
    ////////////////////获取地税接口单位基本信息回调成功///////////////////////////
    function getOrgInfoFormTaxInterfaceSuccess(response){
  		var db01Store=Ext.getCmp("db01").store;
  		var db01Data=new Array(response.data.length); 
  		for(var i=0;i<response.data.length;i++){
  			db01Data[i]=new Ext.data.Record({});
  			db01Data[i].data.check=true;	
  			db01Data[i].data.eab001=response.data[i].eab001;//单位编码
  			db01Data[i].data.aab030=response.data[i].aab030;//税号
  			db01Data[i].data.aae044=response.data[i].aae044;//企业名称
  			db01Data[i].data.aae006=response.data[i].aae006;//企业地址
  			db01Data[i].data.aae053=response.data[i].aae053;//组织机构代码
  			db01Data[i].data.aae045=response.data[i].aae045;//法人姓名
  			db01Data[i].data.aae046=response.data[i].aae046;//法人身份证号
  			db01Data[i].data.aae005_faren=response.data[i].aae005_faren;//法人联系电话
  			db01Data[i].data.aab020=response.data[i].aab020;//经济性质
  			db01Data[i].data.aab022=response.data[i].aab022;//所属行业
  			db01Data[i].data.aae008=response.data[i].aae008;//开户银行
  			db01Data[i].data.aae010=response.data[i].aae010;//银行帐号
  			db01Data[i].data.aae004_jiaofei=response.data[i].aae004_jiaofei;//缴费专管员姓名
  			db01Data[i].data.aae005_jiaofei=response.data[i].aae005_jiaofei;//缴费专管员联系电话
  			db01Data[i].data.eab009="";
            db01Data[i].data.aae007=response.data[i].aae007;//邮编
  		} 
  		db01Store.removeAll();
  		db01Store.add(db01Data);
    }
  	////////////////险种编号的获得///////////////////////
  	function getAae140(){
  		var aab019=document.all.aab019.value;
  		if(aab019!=null&&aab019!=""){
            getEa01Info(aab019,getAae140Success,null);
	  	}
  	}
  	/////////////////////修改单位类型///////////////////////////  
  	function changeAab020(){
  		var aab020=document.all.aab020.value;
  		switch(aab020){
  			case "175": odin.setSelectValue("aab019","60");odin.setSelectValue("aab454","3"); break;//城镇个体工商户
  			default :   odin.setSelectValue("aab019","10");odin.setSelectValue("aab454","1")
  		} 
  		getAae140();	
  		query();	
  	}
    ////////////////获取险种信息成功////////////////////////////////
   	function getAae140Success(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array();
  		var ab02Data_check=new Array();
  		var ab02Data_notcheck=new Array();
  		var m=0,n=0,k=0,g=0;
  		for(var i=0;i<response.data.length;i++){			
  			if(response.data[i].eaa018=="1")
  			{	
  				ab02Data_check[n]=new Ext.data.Record({});		     
  			    ab02Data_check[n].data.check=true;
  			    ab02Data_check[n].data.aae140=response.data[i].aae140;
  		    	ab02Data_check[n].data.aab033=response.data[i].aab033;
  			    ab02Data_check[n].data.aaz289=response.data[i].aaz289;
  			    ab02Data_check[n].data.aab453="1";
  			    ab02Data_check[n].data.eab023="0";
  			    n++;
  			}else{
  				ab02Data_notcheck[m]=new Ext.data.Record({});
  			    ab02Data_notcheck[m].data.check=false;
  			    ab02Data_notcheck[m].data.aae140=response.data[i].aae140;
  		    	ab02Data_notcheck[m].data.aab033=response.data[i].aab033;
  			    ab02Data_notcheck[m].data.aaz289=response.data[i].aaz289;
  			    ab02Data_notcheck[m].data.aab453="1";
  			    ab02Data_notcheck[m].data.eab023="0";
  			    m++;
  			}
  		} 
  		for(g;g<ab02Data_check.length;g++){
  			ab02Data[g]=new Ext.data.Record({});		     
  			ab02Data[g].data.check=true;
  			ab02Data[g].data.aae140=ab02Data_check[g].data.aae140;
  			ab02Data[g].data.aab033=ab02Data_check[g].data.aab033;
  			ab02Data[g].data.aaz289=ab02Data_check[g].data.aaz289;
  			ab02Data[g].data.aab453="1";
  			ab02Data[g].data.eab023="0";
  		}  
  		for(k=g;k<ab02Data_notcheck.length+g;k++){
  			ab02Data[k]=new Ext.data.Record({});		     
  			ab02Data[k].data.check=false;
  			ab02Data[k].data.aae140=ab02Data_notcheck[k-g].data.aae140;
  			ab02Data[k].data.aab033=ab02Data_notcheck[k-g].data.aab033;
  			ab02Data[k].data.aaz289=ab02Data_notcheck[k-g].data.aaz289;
  			ab02Data[k].data.aab453="1";
  			ab02Data[k].data.eab023="0";
  		} 		  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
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
    ///////////////////////清屏///////////////////////
    function clear(){
    	odin.reset();
    }
    ///////////////////////保存/////////////////////////
    function save(){
    	odin.msg="正在批量登记单位....";
    	odin.ext.getCmp('ab02').stopEditing();
  	    odin.ext.getCmp('db01').stopEditing();  
  	    odin.getGridJsonData("ab02"); 
  	    odin.getGridJsonData("db01");    	    
    	odin.submit(document.batchInsureRegForm_org,saveSuccess,saveFail);
    }
    function compute(){}
    
    function excuteExcel(){}
    
    function saveSuccess(){
    	odin.alert("批量登记成功",doOther);
    }
    
    function doOther(){
    	odin.reset();
    }
    
    function saveFail(response){
    	odin.showErrorMessage(response);
    }
    
    //////////////////////盘片导入//////////////////////////////
    function  excuteExcel()
	{
		var gridData=readExcel("13");
 		var db01Store=Ext.getCmp("db01").store;
  		var db01Data=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			db01Data[i-1]=new Ext.data.Record({}); 
	            db01Data[i-1].data.check=true;
                db01Data[i-1].data.aab030=gridData[i][0];
                if(gridData[i][1]!=null&&gridData[i][1]!=""&&gridData[i][1].length==8){
                	db01Data[i-1].data.eab001="00"+gridData[i][1];
                }else{
                	db01Data[i-1].data.eab001=""+gridData[i][1];
                }
	  			db01Data[i-1].data.aae044=gridData[i][2];
	  			db01Data[i-1].data.aae006=gridData[i][3];
	  			db01Data[i-1].data.aae053=gridData[i][4];//组织机构代码
	  			db01Data[i-1].data.aae045=gridData[i][5];
	  			db01Data[i-1].data.aae046=gridData[i][6];	
	  			db01Data[i-1].data.aae005_faren=""+gridData[i][7];	
	  			db01Data[i-1].data.aab020=gridData[i][8];//经济类型
	  			db01Data[i-1].data.aab022=gridData[i][9];//所属行业
	  			db01Data[i-1].data.eab009=gridData[i][10];
	  			db01Data[i-1].data.aae008=gridData[i][11];//开户银行
  			    db01Data[i-1].data.aae010=gridData[i][12];//银行帐号
  			    db01Data[i-1].data.aae004_jiaofei="";//缴费专管员姓名
	  			db01Data[i-1].data.aae005_jiaofei="";//缴费专管员联系电话
	  			
	            db01Data[i-1].data.aae007="";//邮编
	  		}  		
	  		db01Store.removeAll();
	  		db01Store.add(db01Data); 
	  		odin.getGridJsonData("db01");
	  		var db01Data=document.all.db01Data.value;
	  		checkBatchInsureReg(db01Data,checkBatchInsureRegSuccess,null,true,true);
        }
	}
	function checkBatchInsureRegSuccess(response){
		var db01Store=Ext.getCmp("db01").store;
  		var db01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			db01Data[i]=new Ext.data.Record({}); 
            db01Data[i].data.check=response.data[i].check;
            db01Data[i].data.aab030=response.data[i].aab030;
            db01Data[i].data.eab001=response.data[i].eab001;
  			db01Data[i].data.aae044=response.data[i].aae044;
  			db01Data[i].data.aae006=response.data[i].aae006;
  			db01Data[i].data.aae045=response.data[i].aae045;
  			db01Data[i].data.aae046=response.data[i].aae046;	
  			db01Data[i].data.aae005_faren=""+response.data[i].aae005_faren;	
  			db01Data[i].data.aab020=response.data[i].aab020;
  			db01Data[i].data.aab022=response.data[i].aab022;	
  			db01Data[i].data.aae008=response.data[i].aae008;//开户银行
		    db01Data[i].data.aae010=response.data[i].aae010;//银行帐号
		    db01Data[i].data.aae004_jiaofei="";//缴费专管员姓名
  			db01Data[i].data.aae005_jiaofei="";//缴费专管员联系电话
  			db01Data[i].data.eab009=response.data[i].eab009;
            db01Data[i].data.aae007="";//邮编
            db01Data[i].data.aae053=response.data[i].aae053;//组织机构代码
            db01Data[i].data.error=response.data[i].error;
  		}  		
  		db01Store.removeAll();
  		db01Store.add(db01Data); 		
	}
	
	
	var db01Data_old;
  	var clickFlag=true;
 	//////////////////过滤掉已选中的信息////////////////////////
	function filterCheckedInGrid(){
		if(clickFlag){
			var db01Store=Ext.getCmp("db01").store;
	  		var db01Data=new Array();
	  		db01Data_old=new Array();
			var i=0;
			var k=0;
			if(db01Store.data.length>0){		   
		 		while(i<db01Store.data.length){  
			  			if(db01Store.data.itemAt(i).get('check')==false){
			  		    	db01Data[i]=new Ext.data.Record({});
				  			db01Data[i].data.check=false;
				            db01Data[i].data.aab030=db01Store.data.itemAt(i).get('aab030');
				            db01Data[i].data.eab001=db01Store.data.itemAt(i).get('eab001');
				  			db01Data[i].data.aae044=db01Store.data.itemAt(i).get('aae044');
				  			db01Data[i].data.aae006=db01Store.data.itemAt(i).get('aae006');
				  			db01Data[i].data.aae045=db01Store.data.itemAt(i).get('aae045');
				  			db01Data[i].data.aae046=db01Store.data.itemAt(i).get('aae046');	
				  			db01Data[i].data.aae005_faren=db01Store.data.itemAt(i).get('aae005_faren');	
				  			db01Data[i].data.aab020=db01Store.data.itemAt(i).get('aab020');	
				  			db01Data[i].data.aab022=db01Store.data.itemAt(i).get('aab022');	
				  			db01Data[i].data.aae008=db01Store.data.itemAt(i).get('aae008');//开户银行
						    db01Data[i].data.aae010=db01Store.data.itemAt(i).get('aae010');//银行帐号
						    db01Data[i].data.aae004_jiaofei=db01Store.data.itemAt(i).get('aae004_jiaofei');//缴费专管员姓名
				  			db01Data[i].data.aae005_jiaofei=db01Store.data.itemAt(i).get('aae005_jiaofei');//缴费专管员联系电话
				  			db01Data[i].data.eab009=db01Store.data.itemAt(i).get('eab009');
				            db01Data[i].data.aae007=db01Store.data.itemAt(i).get('aae007');//邮编
				            db01Data[i].data.aae053=db01Store.data.itemAt(i).get('aae053');//组织机构代码
				            db01Data[i].data.error=db01Store.data.itemAt(i).get('error');
				  			i++;		
		  			    }else{
		  			        db01Data_old[k]=new Ext.data.Record({});
				  			db01Data_old[k].data.check=true;
				            db01Data_old[k].data.aab030=db01Store.data.itemAt(i).get('aab030');
				            db01Data_old[k].data.eab001=db01Store.data.itemAt(i).get('eab001');
				  			db01Data_old[k].data.aae044=db01Store.data.itemAt(i).get('aae044');
				  			db01Data_old[k].data.aae006=db01Store.data.itemAt(i).get('aae006');
				  			db01Data_old[k].data.aae045=db01Store.data.itemAt(i).get('aae045');
				  			db01Data_old[k].data.aae046=db01Store.data.itemAt(i).get('aae046');	
				  			db01Data_old[k].data.aae005_faren=db01Store.data.itemAt(i).get('aae005_faren');	
				  			db01Data_old[k].data.aab020=db01Store.data.itemAt(i).get('aab020');	
				  			db01Data_old[k].data.aab022=db01Store.data.itemAt(i).get('aab022');	
				  			db01Data_old[k].data.aae008=db01Store.data.itemAt(i).get('aae008');//开户银行
						    db01Data_old[k].data.aae010=db01Store.data.itemAt(i).get('aae010');//银行帐号
						    db01Data_old[k].data.aae004_jiaofei=db01Store.data.itemAt(i).get('aae004_jiaofei');//缴费专管员姓名
				  			db01Data_old[k].data.aae005_jiaofei=db01Store.data.itemAt(i).get('aae005_jiaofei');//缴费专管员联系电话
				  			db01Data_old[k].data.eab009=db01Store.data.itemAt(i).get('eab009');
				            db01Data_old[k].data.aae007=db01Store.data.itemAt(i).get('aae007');//邮编
				            db01Data_old[k].data.aae053=db01Store.data.itemAt(i).get('aae053');//组织机构代码
				            db01Data_old[k].data.error=db01Store.data.itemAt(i).get('error');			        
		  			        db01Store.remove(db01Store.data.itemAt(i));
		  			        k++;
		  			    } 		       
		 		  } 
			  }  
	 		  db01Store.removeAll();
		  	  db01Store.add(db01Data); 			
		}
        clickFlag=false;
	}
	
 	//////////////////过滤掉未选中的信息////////////////////////
	function filterNotCheckedInGrid(){
		if(clickFlag){
			var db01Store=Ext.getCmp("db01").store;
	  		var db01Data=new Array();
	  		db01Data_old=new Array();
			var i=0;
			var k=0;
			if(db01Store.data.length>0){		   
		 		while(i<db01Store.data.length){  
			  			if(db01Store.data.itemAt(i).get('check')==true){
			  		    	db01Data[i]=new Ext.data.Record({});
				  			db01Data[i].data.check=true;
				            db01Data[i].data.aab030=db01Store.data.itemAt(i).get('aab030');
				            db01Data[i].data.eab001=db01Store.data.itemAt(i).get('eab001');
				  			db01Data[i].data.aae044=db01Store.data.itemAt(i).get('aae044');
				  			db01Data[i].data.aae006=db01Store.data.itemAt(i).get('aae006');
				  			db01Data[i].data.aae045=db01Store.data.itemAt(i).get('aae045');
				  			db01Data[i].data.aae046=db01Store.data.itemAt(i).get('aae046');	
				  			db01Data[i].data.aae005_faren=db01Store.data.itemAt(i).get('aae005_faren');	
				  			db01Data[i].data.aab020=db01Store.data.itemAt(i).get('aab020');	
				  			db01Data[i].data.aab022=db01Store.data.itemAt(i).get('aab022');	
				  			db01Data[i].data.aae008=db01Store.data.itemAt(i).get('aae008');//开户银行
						    db01Data[i].data.aae010=db01Store.data.itemAt(i).get('aae010');//银行帐号
						    db01Data[i].data.aae004_jiaofei=db01Store.data.itemAt(i).get('aae004_jiaofei');//缴费专管员姓名
				  			db01Data[i].data.aae005_jiaofei=db01Store.data.itemAt(i).get('aae005_jiaofei');//缴费专管员联系电话
				  			db01Data[i].data.eab009=db01Store.data.itemAt(i).get('eab009');
				            db01Data[i].data.aae007=db01Store.data.itemAt(i).get('aae007');//邮编
				            db01Data[i].data.aae053=db01Store.data.itemAt(i).get('aae053');//组织机构代码
				            db01Data[i].data.error=db01Store.data.itemAt(i).get('error');
				  			i++;		
		  			    }else{
		  			        db01Data_old[k]=new Ext.data.Record({});
				  			db01Data_old[k].data.check=false;
				            db01Data_old[k].data.aab030=db01Store.data.itemAt(i).get('aab030');
				            db01Data_old[k].data.eab001=db01Store.data.itemAt(i).get('eab001');
				  			db01Data_old[k].data.aae044=db01Store.data.itemAt(i).get('aae044');
				  			db01Data_old[k].data.aae006=db01Store.data.itemAt(i).get('aae006');
				  			db01Data_old[k].data.aae045=db01Store.data.itemAt(i).get('aae045');
				  			db01Data_old[k].data.aae046=db01Store.data.itemAt(i).get('aae046');	
				  			db01Data_old[k].data.aae005_faren=db01Store.data.itemAt(i).get('aae005_faren');	
				  			db01Data_old[k].data.aab020=db01Store.data.itemAt(i).get('aab020');	
				  			db01Data_old[k].data.aab022=db01Store.data.itemAt(i).get('aab022');	
				  			db01Data_old[k].data.aae008=db01Store.data.itemAt(i).get('aae008');//开户银行
						    db01Data_old[k].data.aae010=db01Store.data.itemAt(i).get('aae010');//银行帐号
						    db01Data_old[k].data.aae004_jiaofei=db01Store.data.itemAt(i).get('aae004_jiaofei');//缴费专管员姓名
				  			db01Data_old[k].data.aae005_jiaofei=db01Store.data.itemAt(i).get('aae005_jiaofei');//缴费专管员联系电话
				  			db01Data_old[k].data.eab009=db01Store.data.itemAt(i).get('eab009');
				            db01Data_old[k].data.aae007=db01Store.data.itemAt(i).get('aae007');//邮编
				            db01Data_old[k].data.aae053=db01Store.data.itemAt(i).get('aae053');//组织机构代码
				            db01Data_old[k].data.error=db01Store.data.itemAt(i).get('error');			        
		  			        db01Store.remove(db01Store.data.itemAt(i));
		  			        k++;
		  			    } 		       
		 		  } 
			  }  
	 		  db01Store.removeAll();
		  	  db01Store.add(db01Data); 			
		}
        clickFlag=false;
	}	
	
 	//////////////////取消过滤掉的险种////////////////////////
	function cancelfilterInGrid(){
  		if(clickFlag==false){
			var db01Store=Ext.getCmp("db01").store;
	  		var db01Data=new Array();
  		    var i=0
	  		if(db01Data_old!=null&&db01Data_old.length>0){
		  		for(i;i<db01Store.data.length;i++){
		  			db01Data[i]=new Ext.data.Record({});
		  			db01Data[i].data.check=db01Store.data.itemAt(i).get('check');
		            db01Data[i].data.aab030=db01Store.data.itemAt(i).get('aab030');
		            db01Data[i].data.eab001=db01Store.data.itemAt(i).get('eab001');
		  			db01Data[i].data.aae044=db01Store.data.itemAt(i).get('aae044');
		  			db01Data[i].data.aae006=db01Store.data.itemAt(i).get('aae006');
		  			db01Data[i].data.aae045=db01Store.data.itemAt(i).get('aae045');
		  			db01Data[i].data.aae046=db01Store.data.itemAt(i).get('aae046');	
		  			db01Data[i].data.aae005_faren=db01Store.data.itemAt(i).get('aae005_faren');	
		  			db01Data[i].data.aab020=db01Store.data.itemAt(i).get('aab020');	
		  			db01Data[i].data.aab022=db01Store.data.itemAt(i).get('aab022');	
		  			db01Data[i].data.aae008=db01Store.data.itemAt(i).get('aae008');//开户银行
				    db01Data[i].data.aae010=db01Store.data.itemAt(i).get('aae010');//银行帐号
				    db01Data[i].data.aae004_jiaofei=db01Store.data.itemAt(i).get('aae004_jiaofei');//缴费专管员姓名
		  			db01Data[i].data.aae005_jiaofei=db01Store.data.itemAt(i).get('aae005_jiaofei');//缴费专管员联系电话
		  			db01Data[i].data.eab009=db01Store.data.itemAt(i).get('eab009');
		            db01Data[i].data.aae007=db01Store.data.itemAt(i).get('aae007');//邮编
		            db01Data[i].data.aae053=db01Store.data.itemAt(i).get('aae053');//组织机构代码
		            db01Data[i].data.error=db01Store.data.itemAt(i).get('error');
		  		} 
		  		for(var j=i;j<db01Data_old.length+i;j++){
		  			db01Data[j]=new Ext.data.Record({});
		  			db01Data[j].data.check=db01Data_old[j-i].data.check;
		            db01Data[j].data.aab030=db01Data_old[j-i].data.aab030;
		            db01Data[j].data.eab001=db01Data_old[j-i].data.eab001;
		  			db01Data[j].data.aae044=db01Data_old[j-i].data.aae044;
		  			db01Data[j].data.aae006=db01Data_old[j-i].data.aae006;
		  			db01Data[j].data.aae045=db01Data_old[j-i].data.aae045;
		  			db01Data[j].data.aae046=db01Data_old[j-i].data.aae046;	
		  			db01Data[j].data.aae005_faren=db01Data_old[j-i].data.aae005_faren;	
		  			db01Data[j].data.aab020=db01Data_old[j-i].data.aab020;	
		  			db01Data[j].data.aab022=db01Data_old[j-i].data.aab022;	
		  			db01Data[j].data.aae008=db01Data_old[j-i].data.aae008;//开户银行
				    db01Data[j].data.aae010=db01Data_old[j-i].data.aae010;//银行帐号
				    db01Data[j].data.aae004_jiaofei=db01Data_old[j-i].data.aae004_jiaofei;//缴费专管员姓名
		  			db01Data[j].data.aae005_jiaofei=db01Data_old[j-i].data.aae005_jiaofei;//缴费专管员联系电话
		  			db01Data[j].data.eab009=db01Data_old[j-i].data.eab009;
		            db01Data[j].data.aae007=db01Data_old[j-i].data.aae007;//邮编
		            db01Data[j].data.aae053=db01Data_old[j-i].data.aae053;//组织机构代码
		            db01Data[j].data.error=db01Data_old[j-i].data.error;
		  		}  		  
		 		db01Store.removeAll();
			  	db01Store.add(db01Data);  			
	  		}  			
  		}
        clickFlag=true;
	}
	
	function expDb01(){
		expExcel("db01");
	} 

