	  
	var flag1 = true;
	var flag2 = true;
	var flag3 = true;
	var flag4 = true;
	  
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
		flag4 = true;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);	
	}
	
	
	/**
	 * 加载工伤待遇基本信息失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.setSelectValue("eae003"," ");
		document.all.aaz159.value="";
		document.all.eab001.value="";
		document.all.aae044.value="";
		document.all.eae007.value="";
		odin.setSelectValue("aae116"," ");
		odin.setSelectValue("aae145"," ");
		odin.setSelectValue("aae008"," ");
		document.all.aae010.value="";
		document.all.eac014.value="";
		document.all.eac015.value="";
		document.all.eac016.value="";
		document.all.aaz127.value="";
		document.all.eab001s.value="";
		document.all.aae044s.value="";
		document.all.alc020.value="";
		odin.setSelectValue("ala040"," ");
		odin.setSelectValue("alc060"," ");
		document.all.elc001.value="";
		document.all.aae013.value="";
		
		var benefitListStore=Ext.getCmp("list").store;
		benefitListStore.removeAll();
	}
	
	/**
	 * 加载工伤待遇基本信息成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
		odin.setSelectValue("eae003",response.data.eae003);//待遇类别
		document.all.aaz159.value=response.data.aaz159;//人员参保ID
		document.all.eab001.value=response.data.eab001;//单位编码
		document.all.aae044.value=response.data.aae044;//单位名称
		document.all.eae007.value=response.data.eae007;//待遇享受开始时间
		odin.setSelectValue("aae116",response.data.aae116);//待遇发放状态
		odin.setSelectValue("aae145",response.data.aae145);//支付方式
		odin.setSelectValue("aae008",response.data.aae008);//银行行号
		document.all.aae010.value=response.data.aae010;//银行帐号
		document.all.eac014.value=response.data.eac014;//收款人姓名
		document.all.eac015.value=response.data.eac015;//收款人地址
		document.all.eac016.value=response.data.eac016;//收款人邮政编码
		document.all.aaz127.value=response.data.aaz127;//工伤认证ID
		document.all.eab001s.value=response.data.eab001s;//工伤时所在单位编码
		document.all.aae044s.value=response.data.aae044s;//工伤时所在单位名称
		document.all.alc020.value=response.data.alc020;//工伤发生时间
		odin.setSelectValue("ala040",response.data.ala040);//伤残等级
		odin.setSelectValue("alc060",response.data.alc060);//护理依赖等级
		document.all.elc001.value=response.data.elc001;//前12个月平均缴费基数
		document.all.aae013.value=response.data.aae013;//备注

		aae145Change();
		
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	
    function doReset(){
    	odin.reset();
    }

    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
		}
	}
	
    function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//工伤认定登记信息
        	if(flag1){
        		var aac001 = document.all.aac001.value;
            	if(aac001 != null && aac001 != ""){
            		var src = contextPath+"/pages/injurymgmt/allaroundquery/InjuryRegQuery.jsp?aac001="+aac001; 
    				document.getElementById("frame2").src = src;  
    			}
    			flag1 = false;
    		}	
        }
        if(newTab.getId()=="tab3"){//工伤待遇核定信息
        	if(flag2){
	        	var aac001 = document.all.aac001.value;
	            if(aac001 != null && aac001 != ""){
	            	var src = contextPath+"/pages/injurymgmt/allaroundquery/BenefitConfirmQuery.jsp?aac001="+aac001; 
	    			document.getElementById("frame3").src = src;  
	    		}
	    		flag2 = false;
	    	}	
        }
         if(newTab.getId()=="tab4"){//工伤医疗费报销信息
         	if(flag3){
	        	var aac001 = document.all.aac001.value;
	            if(aac001 != null && aac001 != ""){
	            	var src = contextPath+"/pages/injurymgmt/allaroundquery/MedFeeReimburseQuery.jsp?aac001="+aac001; 
	    			document.getElementById("frame4").src = src;  
	    		}
	    		flag3 = false;
	    	}	
        }
         if(newTab.getId()=="tab5"){//工伤待遇支付记录信息
         	if(flag4){
	        	var aac001 = document.all.aac001.value;
	            if(aac001 != null && aac001 != ""){
	            	var src = contextPath+"/pages/injurymgmt/allaroundquery/BenefitPayQuery.jsp?aac001="+aac001; 
	    			document.getElementById("frame5").src = src;  
	    		}
	    		flag4 = false;
	    	}	
        }
	}    
    function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}
    

