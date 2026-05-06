	  
	var flag1 = true;
	var flag2 = true;
	var aac001=null;
    function doSelect(response){
		//人员ID
		aac001=response.aac001;
		document.all.aac001.value=aac001;
		flag1=true;
		flag2=true;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);	
		loadRetireMessage(aac001,loadRetireMessageSucc,null);	
		loadBenefitPayMessageSucc();		
	}
    function doReset(){
    	odin.reset();
    }		
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
		document.all.aae006.value=response.data.aae006;//地址

		odin.setSelectValue("aac008",response.data.aac008);//人员参保状态
		document.all.aae013.value=response.data.aae013;//备注
		
		var benefitListStore=Ext.getCmp("grid3").store;
    	var rs=new Array(response.data.grid3.length);
  		for(i=0;i<response.data.grid3.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid3[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
		
	}
	
    function doReset(){
    	odin.reset();
    }

	

    function beforeTabChange(tabPanel,newTab,currentTab){ 
        if(newTab.getId()=="tab2"){//退休信息
        		var aac001 = document.all.aac001.value;
        		if(aac001 == null || aac001 == ""){
    				return;
    			}
            	loadRetireMessage(aac001,loadRetireMessageSucc,null);	
        }
        if(newTab.getId()=="tab3"){//支付信息
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
	           	loadBenefitPayMessageSucc();	
        }
	}    
    
    function loadRetireMessageSucc(response){
    	
    	document.all.aic162.value=response.data.aic162;//退休时间
		document.all.eae007.value=response.data.eae007;//待遇享受开始年月
		document.all.aic165.value=response.data.aic165;//个人账户总额
		document.all.eic009.value=response.data.eic009;//养老金
		odin.setSelectValue("aae116",response.data.aae116);//待遇发放状态
    	document.all.aae013s.value=response.data.aae013s;//备注
  	    document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		//银行行号
		odin.setSelectValue("aae008",response.data.aae008);
		//银行帐号
		document.all.aae010.value=response.data.aae010;
		var benefitListStore=Ext.getCmp("grid1").store;
    	var rs=new Array(response.data.grid1.length);
  		for(i=0;i<response.data.grid1.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid1[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	
    	flag1 = false;
    }
    
    function loadBenefitPayMessageSucc(){
    	
    	/**var benefitListStore=Ext.getCmp("grid2").store;
    	var rs=new Array(response.data.grid2.length);
  		for(i=0;i<response.data.grid2.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid2[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);**/
  		if(flag2){
	  		var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 ,t.eic013,a.eaz999  from ac82 t,acda a  where t.aac001="+aac001+" and t.eae003 in ('14') and a.eaz047(+)=t.eaz047  order by t.aae002 desc";
									
					var params = {};
	    			params.querySQL = querySQL;
	    			params.sqlType = "SQL";
	    			odin.loadPageGridWithQueryParams('grid2', params);
	    	
	    	flag2 = false;
  		}
    } 
    
    function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
    
    function checkIsNum(str){ 
  		var i,j,strTemp; 
  		strTemp="0123456789"; 
  		for (i=0;i<str.length;i++){ 
    		j=strTemp.indexOf(str.charAt(i));  
    		if (j==-1){ 
    			//说明有字符不合法 
    			return 0; 
    		} 
  		} 
		//说明合法 
		return 1; 
	}  
	
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	
	
    

