/**
*单位修改
*@author 屈文韬
*/

function referOrg() {
	var dto ={};
        dto.billstyle=document.all.billstyle.value;//单子类型 
    	var xgxz='';
    	if(document.all.old_o.checked==true&&xgxz==''){
    		xgxz='old;'
    	}
    	if(document.all.medica_o.checked==true){
    		xgxz=xgxz+'medica;'
    	}
    	if(document.all.injury_o.checked==true){
    		xgxz=xgxz+'injury;'
    	}
    	if(document.all.unemploy_o.checked==true){
    		xgxz=xgxz+'unemploy;'
    	}
    	if(document.all.procreate_o.checked==true){
    		xgxz=xgxz+'procreate;'
    	}
    	if(document.all.landless_o.checked==true){
    		xgxz=xgxz+'landless;'
    	}
    	if(document.all.town_o.checked==true){
    		xgxz=xgxz+'town;'
    	}
    	if(document.all.landtrade_o.checked==true){
    		xgxz=xgxz+'landtrade'
    	}   
	    dto.xgxz=xgxz;
	    var xglx='';
	    if(document.all.dwsjhx_o.checked==true){
	    	xglx='dwsjhx;';
	    }
	    if(document.all.dwjftz_o.checked==true){
	    	xglx=xglx+'dwjftz;';
	    }
	    if(document.all.qt_o.checked==true){
	    	xglx=xglx+'qt';
	    }
	           	    	    
	    dto.xglx=xglx;	
       dto.dwbm=document.all.dwbm_o.value;//单位编码
       dto.dwmc=document.all.dwmc_o.value;//单位名称
       dto.ywks=document.all.ywks_o_combo.value;//业务科室
       dto.kstjr=document.all.kstjr_o_combo.value;//科室提交人
       dto.kstjsj=document.all.kstjsj_o.value;//科室提交时间
       dto.xgyy=""+document.all.xgyy_o.value;//修改原因
       dto.clqd=""+document.all.clqd_o.value;//材料清单
       if(dto.kstjr==""){
       		alert("科室提交人不能为空");
       } 
       if(dto.kstjsj=="") {
       		alert("科室提交时间不能为空");
       }
       
	    orgRefer(dto,orgReferSuccess,failfun,true,true);
}

/**
* 获取单位信息
*/
function getOrgInfo1() {
	//alert(obj.value);
	getOrgInfo(document.all.dwbm_o.value,getOrgInfoSuccess,failfun,true,true);
}

function getOrgInfoSuccess(response) {
	//alert(response.data.aae044);
	//odin.setSelectValue("billstyle",response.data.billstyle);
	document.all.dwmc_o.value=response.data.aae044;
}

////////////////////科室审核///////////////////////////////
    function ksfzrAudit(){
       var dto ={};
        dto.billstyle=document.all.billstyle.value;//单子类型 
    	var xgxz='';
    	if(document.all.old_o.checked==true&&xgxz==''){
    		xgxz='old;'
    	}
    	if(document.all.medica_o.checked==true){
    		xgxz=xgxz+'medica;'
    	}
    	if(document.all.injury_o.checked==true){
    		xgxz=xgxz+'injury;'
    	}
    	if(document.all.unemploy_o.checked==true){
    		xgxz=xgxz+'unemploy;'
    	}
    	if(document.all.procreate_o.checked==true){
    		xgxz=xgxz+'procreate;'
    	}
    	if(document.all.landless_o.checked==true){
    		xgxz=xgxz+'landless;'
    	}
    	if(document.all.town_o.checked==true){
    		xgxz=xgxz+'town;'
    	}
    	if(document.all.landtrade_o.checked==true){
    		xgxz=xgxz+'landtrade'
    	}   
	    dto.xgxz=xgxz;
	    var xglx='';
	    if(document.all.dwsjhx_o.checked==true){
	    	xglx='dwsjhx;';
	    }
	    if(document.all.dwjftz_o.checked==true){
	    	xglx=xglx+'dwjftz;';
	    }
	    if(document.all.qt_o.checked==true){
	    	xglx=xglx+'qt';
	    }
	           	    	    
	    dto.xglx=xglx;	
	    
       dto.moduleid=document.all.moduleid.value
       dto.ksfzr=document.all.ksfzr_o_combo.value;//科室负责人
       dto.ksfzrtjsj=document.all.ksfzrtjsj_o.value;//科室负责人提交时间  	
       dto.dwbm=document.all.dwbm_o.value;//单位编码
       dto.dwmc=document.all.dwmc_o.value;//单位名称
       dto.ywks=document.all.ywks_o.value;//业务科室
       dto.xgyy=document.all.xgyy_o.value+"";//修改原因
       dto.clqd=document.all.clqd_o.value+"";//材料清单
       //alert(dto.xgyy+":"+dto.clqd);
       if(dto.ksfzr==""||dto.ksfzr=="请您选择..."){
       	  alert("科室负责人不允许为空");
       	  return false;
       }
       if(dto.ksfzrtjsj==""){
       	  alert("科室负责人提交时间不允许为空");
       	  return false;
       } 
       orgSectionOfficeAuditing(dto,orgSectionOfficeAuditingSuccess,failfun,true,true);        
    }
    
    ////////////////////领导审核///////////////////////////////
    function orgldaudit(){
       var dto ={};  
       dto.moduleid=document.all.moduleid.value;
       dto.dwldyj=document.all.dwldyj_o.value+"";//单位领导意见
       dto.dwld=document.all.dwld_o_combo.value;//领导    
       dto.dwldtjsj=document.all.dwldtjsj_o.value;//领导提交时间  
       //alert(dto.dwld);
       if(dto.dwldyj==""||dto.dwldyj=="请您选择..."){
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
       //alert(dto);
       orgGuidanceAuditing(dto,orgSectionOfficeAuditingSuccess,failfun,true,true);    
    }
    ////////////////////////模块修改////////////////////////////
    function orgXg(){
       var dto ={};  
       dto.moduleid=document.all.moduleid.value;
       dto.xgsm=document.all.xgsm_o.value+"";//修改说明
       dto.mkxgr=document.all.mkxgr_o.value;//模块修改人	
       dto.mkxgrtjsj=document.all.mkxgrtjsj_o.value;//领模块修改提交时间    
       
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
       orgxg(dto,orgxgSuccess,failfun,true,true);   
    }
    
    ////////////////////////信息人员审核////////////////////////////
    function orgXxaudit(){
       var dto ={};  
       dto.xxrycsyj=document.all.xxrycsyj_o.value+"";//信息人员测试意见
       dto.xxcsr=document.all.xxcsr_o.value;//信息测试人	
       dto.xxcsrtjsj=document.all.xxcsrtjsj_o.value;//信息测试人提交时间    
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
       orgXxTest(dto,orgTest,failfun,true,true);   	
    }
    
   	function orgReferSuccess(response){
    	odin.alert("提交成功！",doOther);
    }
    
    function orgSectionOfficeAuditingSuccess(response){
    	odin.alert("审核成功！",doOther);
    }
    
    function orgxgSuccess(response){
    	odin.alert("修改成功！",doOther);
    }
    
    function orgTest(response){
    	odin.alert("测试成功！",doOther);
    }
    
 //   function doOther(){
 //   	odin.reset();
  //  }
    
    function update3(btn){
    	if(document.all.xiugai3.checked==true){
       	    document.all.billstyle_combo.disabled=false;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=false;
       	    odin.setComboReadOnly('ywks_o',false);
       	    
       	    document.all.old_o.disabled=false;
       	    document.all.medica_o.disabled=false;
       	    document.all.injury_o.disabled=false;
       	    document.all.unemploy_o.disabled=false;
       	    document.all.procreate_o.disabled=false;
       	    document.all.landless_o.disabled=false;
       	    document.all.town_o.disabled=false;
       	    document.all.landtrade_o.disabled=false;
       	    
       	    document.all.dwsjhx_o.disabled=false;
       	    document.all.dwjftz_o.disabled=false;
       	    document.all.qt_o.disabled=false;
       	    
       	    
       	    document.all.dwbm_o.disabled=false;//单位编码
       	    document.all.dwmc_o.disabled=false;//单位名称
       	    document.all.xgyy_o.disabled=false;//修改原因
       	    document.all.clqd_o.disabled=false;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=false;	    
       	    odin.setComboReadOnly('kstjr_o',false);
       	    document.all.kstjsj_o.disabled=false;
    	} else {
			document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       	    
    		document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true;
    	}
    }
    

    ////////////////////界面上的属性赋值/////////////////////////////
    function getOrgBillInfoByModuleidSuccess(response){
    odin.setSelectValue("billstyle",response.data.billstyle);//单子类型
    	changeBillStyle();
       
       var xgxz=""+response.data.xgxz;
       var xgxz1=xgxz.split(";");
        for(var i=0; i<=xgxz1.length; i++) {
       		if(xgxz1[i]=="old") {
       			document.all.old_o.checked=true;
       		} 
       		if(xgxz1[i]=="medica") {
       			document.all.medica_o.checked=true;
       		} 
       		if(xgxz1[i]=="injury") {
       			document.all.injury_o.checked=true;
       		} 
       		if(xgxz1[i]=="unemploy") {
       			document.all.unemploy_o.checked=true;
       		} 
       		if(xgxz1[i]=="procreate") {
       			document.all.procreate_o.checked=true;
       		} 
       		if(xgxz1[i]=="landless") {
       			document.all.landless_o.checked=true;
       		} 
       		if(xgxz1[i]=="town") {
       			document.all.town_o.checked=true;
       		} 
       		if(xgxz1[i]=="landtrade") {
       			document.all.landtrade_o.checked=true;
       		} 
       		
       }
       
       var xglx=""+response.data.xglx;
       var xglx1=xglx.split(";");
       for(var i=0; i<=xglx1.length; i++) {
       		if(xglx1[i]=="dwsjhx") {
       			document.all.dwsjhx_o.checked=true;
       		} 
       		if(xglx1[i]=="dwjftz") {
       			document.all.dwjftz_o.checked=true;
       		} 
       		if(xglx1[i]=="qt") {
       			document.all.qt_o.checked=true;
       		} 
       }
       
       //dto.moduleid=document.all.moduleid_o.value;
        
       odin.setSelectValue("ywks_o",response.data.ywks);//业务科室
       document.all.dwbm_o.value=response.data.dwbm;//单位编码
       document.all.dwmc_o.value=response.data.dwmc;//单位名称
       document.all.xgyy_o.value=response.data.xgyy;//修改原因
       document.all.clqd_o.value=response.data.clqd;//材料清单
       
       odin.setSelectValue("kstjr_o",response.data.kstjr)//提交人
       document.all.kstjsj_o.value=response.data.kstjsj;//时间
       odin.setSelectValue("ksfzr_o",response.data.ksfzr);//科室负责人
       document.all.ksfzrtjsj_o.value=response.data.ksfzrtjsj;//科室负责人提交时间
       document.all.dwldyj_o.value=response.data.dwldyj;//单位领导意见
       odin.setSelectValue("dwld_o",response.data.dwld);//单位领导	   
       document.all.dwldtjsj_o.value=response.data.dwldtjsj;//单位领导提交时间
       document.all.mkxgr_o.value=response.data.mkxgr;//问题修改人
       document.all.xgsm_o.value=response.data.xgsm;//修改说明    
       document.all.mkxgrtjsj_o.value=response.data.mkxgrtjsj;//模块提交时间  
       document.all.xxrycsyj_o.value=response.data.xxrycsyj;//信息人员测试意见
       document.all.xxcsr_o.value=response.data.xxcsr;//信息测试人
       document.all.xxcsrtjsj_o.value=response.data.xxcsrtjsj;//信息测试人提交时间
       
       if(response.data.billflag=="0"){//科室提交
       		document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       		
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true;
         	
         	document.getElementById("button1_o").style.display="none";
	   	    document.getElementById("button2_o").style.display="";
	   	    document.getElementById("xiugai_o").style.display="";
       }
       if(response.data.billflag=="1"){//科室审核
       	document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       	    
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true;
       	    document.all.ksfzr_o_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr_o');
            document.all.ksfzrtjsj_o.disabled=true;//科室负责人提交时间
         	//document.getElementById("label1").innerText="问题描述"; 
         	//document.getElementById("dwldyj_o").innerText="单位领导意见(可以编辑)";
         	//document.getElementById("xgsm_o").innerText="修改说明";
         	//document.getElementById("xxrycsyj").innerText="信息人员测试意见";
         	//document.getElementById("kscsyj").innerText="科室测试意见";         	
         	document.getElementById("button1_o").style.display="none";
  	        document.getElementById("button3_o").style.display="";
  	       // document.getElementById("xiugai_o").style.display="";
       }
       if(response.data.billflag=="2"){//领导审核审核
       		document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       
       	   	document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true;
       	    document.all.ksfzr_o_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr_o');
            document.all.ksfzrtjsj_o.disabled=true;//科室负责人提交时间
            document.all.dwldyj_o.disabled=true;//单位领导意见
            document.all.dwld_o_combo.disabled=true;
            odin.setComboReadOnly("dwld_o");//单位领导	   
            document.all.dwldtjsj_o.disabled=true;//单位领导提交时间           
         	//document.getElementById("label1").innerText="问题描述"; 
         	//document.getElementById("dwldyj_o").innerText="单位领导意见";
         	//document.getElementById("xgsm_o").innerText="修改说明(可以编辑)";
         	//document.getElementById("xxrycsyj").innerText="信息人员测试意见";
         	//document.getElementById("kscsyj").innerText="科室测试意见";          	
         	document.getElementById("button1_o").style.display="none";
	   	    document.getElementById("button4_o").style.display="";
	   	    document.getElementById("xiugai_o").style.display="none";
       }       
       if(response.data.billflag=="3"){//模块修改提交
       document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true;
       	    document.all.ksfzr_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr_o');
            document.all.ksfzrtjsj_o.disabled=true;//科室负责人提交时间
            document.all.dwldyj_o.disabled=true;//单位领导意见
            document.all.dwld_o_combo.disabled=true;
            odin.setComboReadOnly("dwld_o");//单位领导	   
            document.all.dwldtjsj_o.disabled=true;//单位领导提交时间 
		    document.all.mkxgr_o.disabled=true;//问题修改
		    document.all.xgsm_o.disabled=true;//修改说明    
		    document.all.mkxgrtjsj_o.disabled=true;//模块提交时间        
         	document.getElementById("button1_o").style.display="none"; 
	   	    document.getElementById("button5_o").style.display="";    
	   	    document.getElementById("xiugai_o").style.display="none";
       }
       if(response.data.billflag=="4"){//4：信息人员审核
	       document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       	    
       	   document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true; 
       	    document.all.ksfzr_o_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr_o');
            document.all.ksfzrtjsj_o.disabled=true;//科室负责人提交时间
            document.all.dwldyj_o.disabled=true;//单位领导意见
            document.all.dwld_o_combo.disabled=true;
            odin.setComboReadOnly("dwld_o");//单位领导	   
            document.all.dwldtjsj_o.disabled=true;//单位领导提交时间 
		    document.all.mkxgr_o.disabled=true;//问题修改
		    document.all.xgsm_o.disabled=true;//修改说明    
		    document.all.mkxgrtjsj_o.disabled=true;//模块提交时间   
            document.all.xxrycsyj_o.disabled=true;//信息人员测试意见
            document.all.xxcsr_o.disabled=true;//信息测试人
            document.all.xxcsrtjsj_o.disabled=true;//信息测试人提交时间  
         	//document.getElementById("dwldyj_o").innerText="问题描述"; 
         	//document.getElementById("label2").innerText="单位领导意见";
         	//document.getElementById("label3").innerText="修改说明";
         	//document.getElementById("label4").innerText="信息人员测试意见";
         	//document.getElementById("label5").innerText="科室测试意见(可以编辑)";
         	
         	document.getElementById("button1_o").style.display="none";   
         	document.getElementById("xiugai_o").style.display="none";
       }       
       if(response.data.billflag=="5"){//5：科室测试人意见
       	document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       
       	    document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	        	  
       	    document.all.kstjr_o_combo.disabled=true;	  
       	    odin.setComboReadOnly('kstjr_o');  
       	    document.all.kstjsj_o.disabled=true;
       	    document.all.ksfzr_o_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr_o');
            document.all.ksfzrtjsj_o.disabled=true;//科室负责人提交时间
            document.all.dwldyj_o.disabled=true;//单位领导意见
            document.all.dwld_o_combo.disabled=true;
            odin.setComboReadOnly("dwld_o");//单位领导	   
            document.all.dwldtjsj_o.disabled=true;//单位领导提交时间 
		    document.all.mkxgr_o.disabled=true;//问题修改
		    document.all.xgsm_o.disabled=true;//修改说明    
		    document.all.mkxgrtjsj_o.disabled=true;//模块提交时间   
            document.all.xxrycsyj_o.disabled=true;//信息人员测试意见
            document.all.xxcsr_o.disabled=true;//信息测试人
            document.all.xxcsrtjsj_o.disabled=true;//信息测试人提交时间 
            document.all.kscsyj_o.disabled=true;//测试人意见
            document.all.kscsr_o.disabled=true;//科室测试人   
            document.all.kscsrtjsj_o.disabled=true;//科室测试人时间            
         	document.getElementById("label1").innerText="问题描述"; 
         	document.getElementById("label2").innerText="单位领导意见";
         	document.getElementById("label3").innerText="修改说明";
         	document.getElementById("label4").innerText="信息人员测试意见";
         	document.getElementById("label5").innerText="科室测试意见";
         	document.getElementById("button1").style.display="none";  
         	document.getElementById("xiugai_o").style.display="none";
       }  
       if(response.data.billflag=="6"){//单子撤销    
       	   document.all.old_o.disabled=true;
       	    document.all.medica_o.disabled=true;
       	    document.all.injury_o.disabled=true;
       	    document.all.unemploy_o.disabled=true;
       	    document.all.procreate_o.disabled=true;
       	    document.all.landless_o.disabled=true;
       	    document.all.town_o.disabled=true;
       	    document.all.landtrade_o.disabled=true;
       	    
       	    document.all.dwsjhx_o.disabled=true;
       	    document.all.dwjftz_o.disabled=true;
       	    document.all.qt_o.disabled=true;
       	    
       	   document.all.billstyle_combo.disabled=true;
       	    odin.setComboReadOnly('billstyle');
       	    document.all.ywks_o_combo.disabled=true;
       	    odin.setComboReadOnly('ywks_o');
       	    document.all.dwbm_o.disabled=true;//单位编码
       	    document.all.dwmc_o.disabled=true;//单位名称
       	    document.all.xgyy_o.disabled=true;//修改原因
       	    document.all.clqd_o.disabled=true;  //材料清单   	  
       	    document.all.kstjr_o_combo.disabled=true;	    
       	    odin.setComboReadOnly('kstjr_o');
       	    document.all.kstjsj_o.disabled=true; 
       	    document.all.ksfzr_o_combo.disabled=true;//科室负责人
       	    odin.setComboReadOnly('ksfzr_o');
            document.all.ksfzrtjsj_o.disabled=true;//科室负责人提交时间
            document.all.dwldyj_o.disabled=true;//单位领导意见
            document.all.dwld_o_combo.disabled=true;
            odin.setComboReadOnly("dwld_o");//单位领导	   
            document.all.dwldtjsj_o.disabled=true;//单位领导提交时间 
		    document.all.mkxgr_o.disabled=true;//问题修改
		    document.all.xgsm_o.disabled=true;//修改说明    
		    document.all.mkxgrtjsj_o.disabled=true;//模块提交时间   
            document.all.xxrycsyj_o.disabled=true;//信息人员测试意见
            document.all.xxcsr_o.disabled=true;//信息测试人
            document.all.xxcsrtjsj_o.disabled=true;//信息测试人提交时间 
           // document.all.kscsyj.disabled=true;//测试人意见
            //document.all.kscsr.disabled=true;//科室测试人   
            //document.all.kscsrtjsj.disabled=true;//科室测试人时间            
         	//document.getElementById("label1").innerText="问题描述"; 
         	//document.getElementById("label2").innerText="单位领导意见";
         	//document.getElementById("label3").innerText="修改说明";
         	//document.getElementById("label4").innerText="信息人员测试意见";
         	//document.getElementById("label5").innerText="科室测试意见";
         	document.getElementById("button1_o").style.display="none";  
       	    document.all.chexiao3.checked=true;
       	    document.getElementById("xiugai_o").style.display="none";
       }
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
///////////////////////////撤销单子////////////////////////////////
    function chexiao3(obj){
    	
    	if(document.all.chexiao3.checked==true){		
    	   odin.confirm("是否要撤销此单子？",doOther23);
    	}else{
    	   odin.confirm("是否要恢复此单子？",doOther33);

    	} 	
    }
    
     function doOther23(btn){	
    	if(btn=='ok'){
    	   var dto ={};  
	       dto.billflag='6';
	       dto.moduleid=document.all.moduleid.value;
           orgBillStateControl(dto,billStateControlSuccess1,failfun,true,true);     		
    	}else{
    		odin.reset();
    	}
    }
    
    function doOther33(btn){
    	if(btn=='ok'){
    	   var dto ={}; 
    	   dto.billflag='';
    	   dto.moduleid=document.all.moduleid.value;
    	   orgBillStateControl(dto,billStateControlSuccess2,failfun,true,true);   		
    	}else{
    		odin.reset();
    	}   	
    }



