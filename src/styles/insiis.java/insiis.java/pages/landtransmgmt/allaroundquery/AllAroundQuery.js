	  
	var flag1 = true;
	var flag2 = true;
	var flag3 = true;
	
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		flag1 = true;
		flag2 = true;
		flag3 = true;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);	
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
	
		document.all.eab001.value=response.data.eab001;//单位编码
		document.all.aae044.value=response.data.aae044;//单位名称
		document.all.aac033.value=response.data.aac033;//被征地时间
		document.all.aae036.value=response.data.aae036;//申报时间
		odin.setSelectValue("eac070",response.data.eac070);//享受待遇状态
		odin.setSelectValue("aac008",response.data.aac008);//人员参保状态
		odin.setSelectValue("aaz289",response.data.aaz289);//缴费档次
		document.all.aaa041.value=response.data.aaa041;//缴费总额
		document.all.aae005.value=response.data.aae005;//联系电话
		document.all.aae007.value=response.data.aae007;//邮政编码
		document.all.aae006.value=response.data.aae006;//地址
		document.all.aae013.value=response.data.aae013;//备注
		
		var benefitListStore=Ext.getCmp("grid1").store;
    	var rs=new Array(response.data.grid1.length);
  		for(i=0;i<response.data.grid1.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid1[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	
    function doReset(){
    	odin.reset();
    }

   function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
		}
		if(aae145 == "2"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	

    function beforeTabChange(tabPanel,newTab,currentTab){    	
        if(newTab.getId()=="tab2"){//退休信息
        	if(flag1){
        		var aac001 = document.all.aac001.value;
        		if(aac001 == null || aac001 == ""){
    				return;
    			}
            	loadRetireMessage(aac001,loadRetireMessageSucc,null);	
    		}	
        }
        if(newTab.getId()=="tab3"){//支付信息
        	if(flag2){
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
/*    			
	           	var querySQL="select a.aae002,t.eac064,t.aaa036,b.aaa037,t.aae019 " +
						"from Ac82 a,Ac83 t,Aa17 b " +
						"where a.aac001="+aac001+" and a.eaz047=t.eaz047 and a.eae003='13' and t.aaa036=b.aaa036 " +
						"order by a.aae002,t.eac064,t.aaa036";		
*/
				
				var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in('15','12','13') order by t.aae002";
				
				var params = {};
    			params.querySQL = querySQL;
    			params.sqlType = "SQL";
    			odin.loadPageGridWithQueryParams('grid3', params);
    			flag2 = false;
	    	}	
        }
        if(newTab.getId()=="tab4"){//账户信息
        	if(flag3){
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
	           	loadRetrieAccountInfo(aac001,loadRetrieAccountInfoSucc,null);
	    	}	
        }
	}    
    
    function loadRetireMessageSucc(response){
    	
    	document.all.aic162.value=response.data.aic162;//退休时间
		document.all.eae007.value=response.data.eae007;//待遇享受开始年月
		document.all.aic165.value=response.data.aic165;//个人账户总额
		document.all.eic009.value=response.data.eic009;//基本养老金
		odin.setSelectValue("aae116",response.data.aae116);//待遇发放状态
		odin.setSelectValue("aae145",response.data.aae145);//支付方式
		odin.setSelectValue("aae008",response.data.aae008);//银行行号
    	document.all.aae013s.value=response.data.aae013s;//备注
    	document.all.aae010.value=response.data.aae010;//银行帐号
		document.all.eac014.value=response.data.eac014;//收款人姓名
		document.all.eac015.value=response.data.eac015;//收款人地址
		document.all.eac016.value=response.data.eac016;//收款人邮政编码
    	document.all.eaz049.value=response.data.eaz049;//开户银行名称
		document.all.aae009.value=response.data.aae009;//银行账户名称
    	odin.setSelectValue("eae021",response.data.eae021);//领取人与参保人关系
		document.all.aae133.value=response.data.aae133;//领取人姓名
		document.all.aae136.value=response.data.aae136;//领取人证件号码
	
		aae145Change();
		
		var benefitListStore=Ext.getCmp("grid2").store;
    	var rs=new Array(response.data.grid2.length);
  		for(i=0;i<response.data.grid2.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid2[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	
    	flag1 = false;
    }
    
    function loadBenefitPayMessageSucc(response){
    	
    	var benefitListStore=Ext.getCmp("grid3").store;
    	var rs=new Array(response.data.grid3.length);
  		for(i=0;i<response.data.grid3.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid3[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	
    	flag2 = false;
    } 
    
    function loadRetrieAccountInfoSucc(response){
    	
    	var benefitListStore1 = Ext.getCmp("grid4").store;
    	var rs1 = new Array(response.data.grid4.length);
  		for(i=0;i<response.data.grid4.length;i++){
    		rs1[i] = new Ext.data.Record(response.data.grid4[i]);
    	}
		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);
    	
    	var benefitListStore=Ext.getCmp("grid5").store;
    	var rs=new Array(response.data.grid5.length);
  		for(i=0;i<response.data.grid5.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid5[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	
    	flag3 = false;
    	
    }	
    
    function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/landtransmgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
    

