/**
 * 模块修改
 * @author 周兆巍
 *
 */

    //////////////////////模块问题提交/////////////////////////////////
    function refer(){
       var dto ={};
       dto.billstyle=document.all.billstyle.value;//单子类型
       dto.mkmc=document.all.mkmc.value;//模块名称
       dto.lxdh=document.all.lxdh.value;//模块名称
       dto.ywks=document.all.ywks.value;//业务科室
       dto.wtms=document.all.wtms.value;//问题描述
       dto.kstjr=document.all.kstjr.value;//科室提交人
       dto.kstjsj=document.all.kstjsj.value;//科室提交时间
       if(dto.mkmc==""){
       	  alert("模块名称不允许为空");
       	  return false;
       }
       if(dto.ywks==""){
       	  alert("业务科室不允许为空");
       	  return false;
       }  
       if(dto.wtms==""){
       	  alert("问题描述不允许为空");
       	  return false;
       }
       if(dto.kstjr==""){
       	  alert("科室提交人不允许为空");
       	  return false;
       }
       if(dto.kstjsj==""){
       	  alert("科室提交时间不允许为空");
       	  return false;
       }   
       problemRefer(dto,problemReferSuccess,failfun,true,true);
    }
    
    ////////////////////科室审核///////////////////////////////
    function audit(){
       var dto ={}; 
       dto.ksfzr=document.all.ksfzr.value;//科室负责人
       dto.ksfzrtjsj=document.all.ksfzrtjsj.value;//时间  	
       dto.moduleid=document.all.moduleid.value;//模块ID
       dto.mkmc=document.all.mkmc.value;//模块名称
       dto.lxdh=document.all.lxdh.value;//模块名称
       dto.ywks=document.all.ywks.value;//业务科室
       dto.wtms=document.all.wtms.value;//问题描述
       if(dto.ksfzr==""){
       	  alert("科室负责人不允许为空");
       	  return false;
       }
       if(dto.ksfzrtjsj==""){
       	  alert("科室负责人提交时间不允许为空");
       	  return false;
       } 
       sectionOfficeAuditing(dto,sectionOfficeAuditingSuccess,failfun,true,true);        
    }
    
    ////////////////////领导审核///////////////////////////////
    function ldaudit(){
       var dto ={};  
       dto.dwldyj=document.all.dwldyj.value;//单位领导意见
       dto.moduleid=document.all.moduleid.value; 	
       dto.dwld=document.all.dwld.value;//领导    
       dto.dwldtjsj=document.all.dwldtjsj.value;//领导提交时间  
       if(dto.dwldyj==""){
       	  alert("单位领导意见不允许为空");
       	  return false;
       }
       if(dto.dwld==""){
       	  alert("领导签名不允许为空");
       	  return false;
       } 
       if(dto.dwldtjsj==""){
       	  alert("领导提交时间不允许为空");
       	  return false;
       }    
       guidanceAuditing(dto,sectionOfficeAuditingSuccess,failfun,true,true);    
    }
    ////////////////////////模块修改////////////////////////////
    function mkupdate(){
       var dto ={};  
       dto.xgsm=document.all.xgsm.value;//修改说明
       dto.mkxgr=document.all.mkxgr.value;//模块修改人	
       dto.mkxgrtjsj=document.all.mkxgrtjsj.value;//领模块修改提交时间    
       dto.moduleid=document.all.moduleid.value;
       if(dto.xgsm==""){
       	  alert("修改说明不允许为空");
       	  return false;
       }
       if(dto.mkxgr==""){
       	  alert("模块修改人不允许为空");
       	  return false;
       } 
       if(dto.mkxgrtjsj==""){
       	  alert("模块修改提交时间不允许为空");
       	  return false;
       }    
       moduleUpdate(dto,moduleUpdateSuccess,failfun,true,true);   
    }
    
    ////////////////////////信息人员审核////////////////////////////
    function xxaudit(){
       var dto ={};  
       dto.xxrycsyj=document.all.xxrycsyj.value;//信息人员测试意见
       dto.xxcsr=document.all.xxcsr.value;//信息测试人	
       dto.xxcsrtjsj=document.all.xxcsrtjsj.value;//信息测试人提交时间    
       dto.moduleid=document.all.moduleid.value;
       if(dto.xxrycsyj==""){
       	  alert("信息人员测试意见不允许为空");
       	  return false;
       }
       if(dto.xxcsr==""){
       	  alert("信息测试人不允许为空");
       	  return false;
       } 
       if(dto.xxcsrtjsj==""){
       	  alert("信息测试人提交时间 不允许为空");
       	  return false;
       }   
       xxTest(dto,test,failfun,true,true);   	
    }
    
    //////////////////科室审核//////////////////////
    function ksaudit(){
       var dto ={};  
       dto.kscsyj=document.all.kscsyj.value;//科室人员测试意见
       dto.kscsr=document.all.kscsr.value;//科室测试人
       dto.kscsrtjsj=document.all.kscsrtjsj.value;//科室测试人提交时间    
       dto.moduleid=document.all.moduleid.value;
       if(dto.kscsyj==""){
       	  alert("科室人员测试意见不允许为空");
       	  return false;
       }
       if(dto.kscsr==""){
       	  alert("科室测试人不允许为空");
       	  return false;
       } 
       if(dto.kscsrtjsj==""){
       	  alert("科室测试人提交时间不允许为空");
       	  return false;
       }  
       ksTest(dto,test,failfun,true,true);   
    }
    
    function problemReferSuccess(response){
    	odin.alert("提交成功！",doOther);
    }
    
    function sectionOfficeAuditingSuccess(response){
    	odin.alert("审核成功！",doOther);
    }
    
    function moduleUpdateSuccess(response){
    	odin.alert("修改成功！",doOther);
    }
    
    function test(response){
    	odin.alert("测试成功！",doOther);
    }
    
    function doOther(){
    	odin.reset();
    }
    
    function update(btn){
    	if(document.all.xiugai.checked==true){
       	    document.all.ywks_combo.disabled=false;
       	    odin.setComboReadOnly('ywks',false);
       	    document.all.mkmc.disabled=false;
       	    document.all.lxdh.disabled=false;
       	    document.all.wtms.disabled=false;      	  
       	    document.all.ksfzr_combo.disabled=false;//科室负责人
       	    odin.setComboReadOnly('ksfzr',false);
            document.all.ksfzrtjsj.disabled=false;//科室负责人提交时间
         	document.getElementById("label1").innerText="问题描述(可以编辑)"; 
         	document.getElementById("label2").innerText="单位领导意见";
    	}
    }
    
    function failfun(response){
    	odin.showErrorMessage(response);
    	odin.reset();
    }
    ////////////////////界面上的属性赋值/////////////////////////////
    function getBillInfoByModuleidSuccess(response){
    	
       odin.setSelectValue("billstyle",response.data.billstyle);//单子类型
       odin.setSelectValue("ywks",response.data.ywks);
       document.all.mkmc.value=response.data.mkmc;//模块名称
       document.all.lxdh.value=response.data.lxdh;//联系电话
       document.all.wtms.value=response.data.wtms;//问题描述
       odin.setSelectValue("kstjr",response.data.kstjr)//提交人
       document.all.kstjsj.value=response.data.kstjsj;//时间
       odin.setSelectValue("ksfzr",response.data.ksfzr);//科室负责人
       document.all.ksfzrtjsj.value=response.data.ksfzrtjsj;//科室负责人提交时间
       document.all.dwldyj.value=response.data.dwldyj;//单位领导意见
       odin.setSelectValue("dwld",response.data.dwld);//单位领导	   
       document.all.dwldtjsj.value=response.data.dwldtjsj;//单位领导提交时间
       document.all.mkxgr.value=response.data.mkxgr;//问题修改人
       document.all.xgsm.value=response.data.xgsm;//修改说明    
       document.all.mkxgrtjsj.value=response.data.mkxgrtjsj;//模块提交时间  
       document.all.xxrycsyj.value=response.data.xxrycsyj;//信息人员测试意见
       document.all.xxcsr.value=response.data.xxcsr;//信息测试人
       document.all.xxcsrtjsj.value=response.data.xxcsrtjsj;//信息测试人提交时间
       document.all.kscsyj.value=response.data.kscsyj;//测试人意见
       document.all.kscsr.value=response.data.kscsr;//科室测试人   
       document.all.kscsrtjsj.value=response.data.kscsrtjsj;//科室测试人时间
       if(response.data.billflag=="0"){//科室提交
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr');
       	    document.all.kstjsj.disabled=true;
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见";         	
         	document.getElementById("button1").style.display="none";
	   	    document.getElementById("button2").style.display="";
	   	    document.getElementById("button3").style.display="";
       }
       if(response.data.billflag=="1"){//科室审核
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr');  
       	    document.all.kstjsj.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr');
            document.all.ksfzrtjsj.disabled=true;//科室负责人提交时间
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见(可以编辑)";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见";         	
         	document.getElementById("button1").style.display="none";
  	        document.getElementById("button4").style.display="";
       }
       if(response.data.billflag=="2"){//领导审核审核
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr');  
       	    document.all.kstjsj.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr');
            document.all.ksfzrtjsj.disabled=true;//科室负责人提交时间
            document.all.dwldyj.disabled=true;//单位领导意见
            document.all.dwld_combo.disabled=true;
            odin.setComboReadOnly("dwld");//单位领导	   
            document.all.dwldtjsj.disabled=true;//单位领导提交时间           
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明(可以编辑)";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见";          	
         	document.getElementById("button1").style.display="none";
	   	    document.getElementById("button5").style.display="";
       }       
       if(response.data.billflag=="3"){//模块修改提交
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr');  
       	    document.all.kstjsj.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr');
            document.all.ksfzrtjsj.disabled=true;//科室负责人提交时间
            document.all.dwldyj.disabled=true;//单位领导意见
            document.all.dwld_combo.disabled=true;
            odin.setComboReadOnly("dwld");//单位领导	   
            document.all.dwldtjsj.disabled=true;//单位领导提交时间 
		    document.all.mkxgr.disabled=true;//问题修改
		    document.all.xgsm.disabled=true;//修改说明    
		    document.all.mkxgrtjsj.disabled=true;//模块提交时间        
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见(可以编辑)";
         	document.getElementById("label5").innerText="科室测试意见";          	
         	document.getElementById("button1").style.display="none"; 
	   	    document.getElementById("button6").style.display="";    
       }
       if(response.data.billflag=="4"){//4：信息人员审核
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr');  
       	    document.all.kstjsj.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr');
            document.all.ksfzrtjsj.disabled=true;//科室负责人提交时间
            document.all.dwldyj.disabled=true;//单位领导意见
            document.all.dwld_combo.disabled=true;
            odin.setComboReadOnly("dwld");//单位领导	   
            document.all.dwldtjsj.disabled=true;//单位领导提交时间 
		    document.all.mkxgr.disabled=true;//问题修改
		    document.all.xgsm.disabled=true;//修改说明    
		    document.all.mkxgrtjsj.disabled=true;//模块提交时间   
            document.all.xxrycsyj.disabled=true;//信息人员测试意见
            document.all.xxcsr.disabled=true;//信息测试人
            document.all.xxcsrtjsj.disabled=true;//信息测试人提交时间  
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见(可以编辑)";
         	
         	document.getElementById("button1").style.display="none";
	   	    document.getElementById("button7").style.display="";    
       }       
       if(response.data.billflag=="5"){//5：科室测试人意见
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr');  
       	    document.all.kstjsj.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr');
            document.all.ksfzrtjsj.disabled=true;//科室负责人提交时间
            document.all.dwldyj.disabled=true;//单位领导意见
            document.all.dwld_combo.disabled=true;
            odin.setComboReadOnly("dwld");//单位领导	   
            document.all.dwldtjsj.disabled=true;//单位领导提交时间 
		    document.all.mkxgr.disabled=true;//问题修改
		    document.all.xgsm.disabled=true;//修改说明    
		    document.all.mkxgrtjsj.disabled=true;//模块提交时间   
            document.all.xxrycsyj.disabled=true;//信息人员测试意见
            document.all.xxcsr.disabled=true;//信息测试人
            document.all.xxcsrtjsj.disabled=true;//信息测试人提交时间 
            document.all.kscsyj.disabled=true;//测试人意见
            document.all.kscsr.disabled=true;//科室测试人   
            document.all.kscsrtjsj.disabled=true;//科室测试人时间            
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见";
         	document.getElementById("button1").style.display="none";  
       }  
       if(response.data.billflag=="6"){//单子撤销    
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_combo.disabled=true;
       	    odin.setComboReadOnly('ywks');
       	    document.all.mkmc.disabled=true;
       	    document.all.lxdh.disabled=true;
       	    document.all.wtms.disabled=true;      	  
       	    document.all.kstjr_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr');  
       	    document.all.kstjsj.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr');
            document.all.ksfzrtjsj.disabled=true;//科室负责人提交时间
            document.all.dwldyj.disabled=true;//单位领导意见
            document.all.dwld_combo.disabled=true;
            odin.setComboReadOnly("dwld");//单位领导	   
            document.all.dwldtjsj.disabled=true;//单位领导提交时间 
		    document.all.mkxgr.disabled=true;//问题修改
		    document.all.xgsm.disabled=true;//修改说明    
		    document.all.mkxgrtjsj.disabled=true;//模块提交时间   
            document.all.xxrycsyj.disabled=true;//信息人员测试意见
            document.all.xxcsr.disabled=true;//信息测试人
            document.all.xxcsrtjsj.disabled=true;//信息测试人提交时间 
            document.all.kscsyj.disabled=true;//测试人意见
            document.all.kscsr.disabled=true;//科室测试人   
            document.all.kscsrtjsj.disabled=true;//科室测试人时间            
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见";
         	document.getElementById("button1").style.display="none";  
       	    document.all.chexiao.checked=true;
       }
    }
    
    function chexiao(obj){
    	
    	if(document.all.chexiao.checked==true){		
    	   odin.confirm("是否要撤销此单子？",doOther2);
    	}else{
    	   odin.confirm("是否要恢复此单子？",doOther3);

    	} 	
    }
    
    function doOther2(btn){	
    	if(btn=='ok'){
    	   var dto ={};  
	       dto.billflag='6';
	       dto.moduleid=document.all.moduleid.value;
           billStateControl(dto,billStateControlSuccess1,failfun,true,true);     		
    	}else{
    		odin.reset();
    	}
    }
    
    function doOther3(btn){
    	if(btn=='ok'){
    	   var dto ={}; 
    	   dto.billflag='';
    	   dto.moduleid=document.all.moduleid.value;
    	   billStateControl(dto,billStateControlSuccess2,failfun,true,true);   		
    	}else{
    		odin.reset();
    	}   	
    }
    
    function billStateControlSuccess1(response){
    	odin.alert("撤销成功！",doOther);
    }
    
    function billStateControlSuccess2(response){
    	odin.alert("恢复成功！",doOther);
    }
    
    ///////////////////修改模块类型/////////////////////////////
    function changeBillStyle(){
        var billstyle=document.all.billstyle.value;
    	if(billstyle=='1'){
    	   document.getElementById("moudle").style.display="";  
    	   document.getElementById("personData").style.display="none";    	
    	   document.getElementById("orgData").style.display="none";	
    	}
    	if(billstyle=='2'){
    	   document.getElementById("moudle").style.display="none";  
    	   document.getElementById("personData").style.display=""; 
    	   document.getElementById("orgData").style.display="none";	   		
    	}
    	if(billstyle=='3'){
    	   document.getElementById("moudle").style.display="none";  
    	   document.getElementById("personData").style.display="none"; 
    	   document.getElementById("orgData").style.display="";	   		
    	}    	
    }
    	

