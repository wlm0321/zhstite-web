/**
 * 个人数据修改
 * @author 周兆巍
 *
 */
 
 
    function refer_p(){
    	var dto ={};
        dto.billstyle=document.all.billstyle.value;//单子类型 
    	var xgxz='';
    	if(document.all.old_p.checked==true&&xgxz==''){
    		xgxz='old;'
    	}
    	if(document.all.medica_p.checked==true){
    		xgxz=xgxz+'medica;'
    	}
    	if(document.all.injury_p.checked==true){
    		xgxz=xgxz+'injury;'
    	}
    	if(document.all.unemploy_p.checked==true){
    		xgxz=xgxz+'unemploy;'
    	}
    	if(document.all.procreate_p.checked==true){
    		xgxz=xgxz+'procreate;'
    	}
    	if(document.all.landless_p.checked==true){
    		xgxz=xgxz+'landless;'
    	}
    	if(document.all.town_p.checked==true){
    		xgxz=xgxz+'town;'
    	}
    	if(document.all.landtrade_p.checked==true){
    		xgxz=xgxz+'landtrade'
    	}   
	    dto.xgxz=xgxz;
	    var xglx='';
	    if(document.all.xmxg_p.checked==true){
	    	xglx='xmxg;';
	    }
	    if(document.all.sfzxg_p.checked==true){
	    	xglx=xglx+'sfzxg;';
	    }
	    if(document.all.cjgzrqxg_p.checked==true){
	    	xglx=xglx+'cjgzrqxg;';
	    }
	    if(document.all.gryssjhx_p.checked==true){
	    	xglx=xglx+'gryssjhx;';
	    }	
	    if(document.all.qt_p.checked==true){
	    	xglx=xglx+'qt';
	    }	
	    dto.xglx=xglx;	
	    dto.ywks=document.all.ywksp.value;
	    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`
	    //修改前数据
	    dto.sch=document.all.sch_p.value; //手册号
	    dto.xm=document.all.xm_p.value;	//姓名
	    dto.sfz=document.all.sfz_p.value;	//身份证
	    dto.cjgzsj=document.all.cjgzsj_p.value;	//参加工作日期
	    dto.xgyy=document.all.xgyy_p.value;	//修改原因
	    dto.clqd=document.all.clqd_p.value;		//材料清单
	    
	    //修改后数据
	    dto.xmxgh=document.all.xmxgh_p.value;	//姓名修改后
	    dto.sfzxgh=document.all.sfzxgh_p.value;	//身份证修改后
	    dto.cjgzsjxgh=document.all.cjgzsjxgh_p.value;	//参加工作时间修改后
	    
	    dto.kstjr=document.all.kstjrp.value;		//提交人
	    dto.kstjsj=document.all.kstjsj_p.value;	//提交时间
	    //输入控制
	    if(dto.sch==""){
	    	alert("手册号不能为空！");
	    }else if(dto.xgyy==""){
	    	alert("修改原因不能为空");
	    }else if(dto.kstjr==""){
	    	alert("提交人不能为空");
	    }else if(dto.kstjsj==""){
	    	alert("提交时间不能为空");
	    }else{
	    	personRefer(dto,personReferSuccess,failfun,true,true);
	    }
    }
    
    function changeXgyy(){
    	document.all.xgyy_p.value='';
    }
    
    function changeClqd(){
    	document.all.clqd_p.value='';
    }
    
    function getPInfo(obj){
        getPersonInfo(obj.value,getPersonInfoSuccess,failfun,true,true);
    }
    
    function getPersonInfoSuccess(response){
    	document.all.xm_p.value=response.data.aac003;
    	document.all.sfz_p.value=response.data.aae135;
    	var aac007=""+response.data.aac007;
    	document.all.cjgzsj_p.value=aac007.substr(0,4)+"-"+aac007.substr(4,2)+"-"+aac007.substr(6,2); 	
    }
    
    function personReferSuccess(){
    	odin.alert("提交成功",clear);
    }
    
    function getPersonInfoByModuleidSuccess(response){
    	document.all.billstyle_combo.disabled=true;
    	document.getElementById("moudle").style.display="none";  
    	document.getElementById("personData").style.display=""; 
    	odin.setSelectValue("billstyle",response.data.billstyle);
    	odin.setComboReadOnly("billstyle");
    	
    	//修改险种
    	document.all.old_p.disabled=true;
    	document.all.medica_p.disabled=true;
    	document.all.injury_p.disabled=true;
    	document.all.unemploy_p.disabled=true;
    	document.all.procreate_p.disabled=true;
    	document.all.landless_p.disabled=true;
    	document.all.town_p.disabled=true;
    	document.all.landtrade_p.disabled=true;
    	var xgxz = response.data.xgxz;
    	if(xgxz.indexOf("old") != -1){
    		document.all.old_p.checked=true;
    	}
    	if(xgxz.indexOf("medica") != -1){
    		document.all.medica_p.checked=true;
    	}
    	if(xgxz.indexOf("injury") != -1){
    		document.all.injury_p.checked=true;
    	}
    	if(xgxz.indexOf("unemploy") != -1){
    		document.all.unemploy_p.checked=true;
    	}
    	if(xgxz.indexOf("procreate") != -1){
    		document.all.procreate_p.checked=true;
    	}
    	if(xgxz.indexOf("landless") != -1){
    		document.all.landless_p.checked=true;
    	}
    	if(xgxz.indexOf("town") != -1){
    		document.all.town_p.checked=true;
    	}
    	if(xgxz.indexOf("landtrade") != -1){
    		document.all.landtrade_p.checked=true;
    	}
    	
    	//修改类型
    	var xglx = response.data.xglx;
    	document.all.xmxg_p.disabled=true;
    	document.all.sfzxg_p.disabled=true;
    	document.all.cjgzrqxg_p.disabled=true;
    	document.all.gryssjhx_p.disabled=true;
    	document.all.qt_p.disabled=true;
    	if(xglx.indexOf("xmxg") != -1){
    		document.all.xmxg_p.checked=true;
    	}
    	if(xglx.indexOf("sfzxg") != -1){
    		document.all.sfzxg_p.checked=true;
    	}
    	if(xglx.indexOf("cjgzrqxg") != -1){
    		document.all.cjgzrqxg_p.checked=true;
    	}
    	if(xglx.indexOf("gryssjhx") != -1){
    		document.all.gryssjhx_p.checked=true;
    	}
    	if(xglx.indexOf("qt") != -1){
    		document.all.qt_p.checked=true;
    	}
    	
    	//业务科室
    	odin.setSelectValue("ywksp",response.data.ywks);
    	document.all.ywksp_combo.disabled=true;
    	odin.setComboReadOnly("ywksp");
    	
    	//原数据
    	document.all.sch_p.disabled=true;
    	document.all.sch_p.value=response.data.sch;
    	document.all.xm_p.value=response.data.xm;
    	document.all.sfz_p.value=response.data.sfz;
    	document.all.cjgzsj_p.value=response.data.cjgzsj;
    	document.all.xgyy_p.disabled=true;
    	document.all.xgyy_p.value=response.data.xgyy;
    	document.all.clqd_p.disabled=true;
    	document.all.clqd_p.value=response.data.clqd;
    	
    	//修改后数据
    	document.all.xmxgh_p.disabled=true;
    	document.all.sfzxgh_p.disabled=true;
    	document.all.cjgzsjxgh_p.disabled=true;
    	document.all.kstjrp_combo.disabled=true;
    	document.all.kstjsj_p.disabled=true;
    	odin.setComboReadOnly("kstjrp");
    	document.all.xmxgh_p.value=response.data.xmxgh;
    	document.all.sfzxgh_p.value=response.data.sfzxgh;
    	document.all.cjgzsjxgh_p.value=response.data.cjgzsjxgh;
    	odin.setSelectValue("kstjrp",response.data.kstjr);
    	document.all.kstjsj_p.value=response.data.kstjsj;
    	document.getElementById("p1").style.display="none"; 
    	if(response.data.billflag=="0"){
    		document.getElementById("p2").style.display=""; 
    		document.getElementById("p3").style.display=""; 
    		document.getElementById("p4").style.display="none"; 
    		document.getElementById("p5").style.display="none"; 
    		document.getElementById("p6").style.display="none"; 
    		document.all.dwldyj_p.disabled=true;
    		document.all.dwldp_combo.disabled=true;
    		odin.setComboReadOnly("dwldp");
    		document.all.dwldtjsj_p.disabled=true;
    		document.all.xgsm_p.disabled=true;
    		document.all.mkxgr_p.disabled=true;
    		document.all.mkxgrtjsj_p.disabled=true;
    		document.all.xxrycsyj_p.disabled=true;
    		document.all.xxcsr_p.disabled=true;
    		document.all.xxcsrtjsj_p.disabled=true;
    	}else if(response.data.billflag=="1"){
    		document.getElementById("p2").style.display="none"; 
    		document.getElementById("p3").style.display="none"; 
    		document.getElementById("p4").style.display=""; 
    		document.getElementById("p5").style.display="none"; 
    		document.getElementById("p6").style.display="none";
    		odin.setSelectValue("ksfzrp",response.data.ksfzr);
    		document.all.ksfzrtjsjp.value=response.data.ksfzrtjsj;
    		document.all.dwldyj_p.disabled=false;
    		document.all.dwldp_combo.disabled=false;
    		odin.setComboReadOnly("dwldp",false);
    		document.all.dwldtjsj_p.disabled=false;
    		document.all.ksfzrp_combo.disabled=true;
    		document.all.ksfzrtjsjp.disabled=true;
    		odin.setComboReadOnly("ksfzrp");
    		document.all.xgsm_p.disabled=true;
    		document.all.mkxgr_p.disabled=true;
    		document.all.mkxgrtjsj_p.disabled=true;
    		document.all.xxrycsyj_p.disabled=true;
    		document.all.xxcsr_p.disabled=true;
    		document.all.xxcsrtjsj_p.disabled=true;
    	}else if(response.data.billflag=="2"){
    		document.getElementById("p2").style.display="none"; 
    		document.getElementById("p3").style.display="none"; 
    		document.getElementById("p4").style.display="none"; 
    		document.getElementById("p5").style.display=""; 
    		document.getElementById("p6").style.display="none";
    		
    		odin.setSelectValue("ksfzrp",response.data.ksfzr);
    		document.all.ksfzrtjsjp.value=response.data.ksfzrtjsj;
    		document.all.dwldyj_p.value=response.data.dwldyj;
    		odin.setSelectValue("dwldp",response.data.dwld);
    		document.all.dwldtjsj_p.value=response.data.dwldtjsj;
    		document.all.ksfzrp_combo.disabled=true;
    		document.all.ksfzrtjsjp.disabled=true;
    		odin.setComboReadOnly("ksfzrp");
    		document.all.dwldyj_p.disabled=true;
    		document.all.dwldp_combo.disabled=true;
    		odin.setComboReadOnly("dwldp");
    		document.all.dwldtjsj_p.disabled=true;
    		document.all.xxrycsyj_p.disabled=true;
    		document.all.xxcsr_p.disabled=true;
    		document.all.xxcsrtjsj_p.disabled=true;
    	}else if(response.data.billflag=="3"){
    		document.getElementById("p2").style.display="none"; 
    		document.getElementById("p3").style.display="none"; 
    		document.getElementById("p4").style.display="none"; 
    		document.getElementById("p5").style.display="none";
    		document.getElementById("p6").style.display=""; 
    		odin.setSelectValue("ksfzrp",response.data.ksfzr);
    		document.all.ksfzrtjsjp.value=response.data.ksfzrtjsj;
    		document.all.dwldyj_p.value=response.data.dwldyj;
    		odin.setSelectValue("dwldp",response.data.dwld);
    		document.all.dwldtjsj_p.value=response.data.dwldtjsj;
    		document.all.xgsm_p.value=response.data.xgsm;
    		document.all.mkxgr_p.value=response.data.mkxgr;
    		document.all.mkxgrtjsj_p.value=response.data.mkxgrtjsj;
    		document.all.ksfzrp_combo.disabled=true;
    		document.all.ksfzrtjsjp.disabled=true;
    		odin.setComboReadOnly("ksfzrp");
    		document.all.dwldyj_p.disabled=true;
    		document.all.dwldp_combo.disabled=true;
    		odin.setComboReadOnly("dwldp");
    		document.all.dwldtjsj_p.disabled=true;
    		document.all.xgsm_p.disabled=true;
    		document.all.mkxgr_p.disabled=true;
    		document.all.mkxgrtjsj_p.disabled=true;
    	}else if(response.data.billflag=="6"){
    		document.all.drop_person.checked=true;
    		document.getElementById("p2").style.display="none"; 
    		document.getElementById("p3").style.display="none"; 
    		document.getElementById("p4").style.display="none"; 
    		document.getElementById("p5").style.display="none";
    		document.getElementById("p6").style.display="none";
    		
    		odin.setSelectValue("ksfzrp",response.data.ksfzr);
    		document.all.ksfzrtjsjp.value=response.data.ksfzrtjsj;
    		document.all.dwldyj_p.value=response.data.dwldyj;
    		odin.setSelectValue("dwldp",response.data.dwld);
    		document.all.dwldtjsj_p.value=response.data.dwldtjsj;
    		document.all.xgsm_p.value=response.data.xgsm;
    		document.all.mkxgr_p.value=response.data.mkxgr;
    		document.all.mkxgrtjsj_p.value=response.data.mkxgrtjsj;
    		document.all.xxrycsyj_p.value=response.data.xxrycsyj;
    		document.all.xxcsr_p.value=response.data.xxcsr;
    		document.all.xxcsrtjsj_p.value=response.data.xxcsrtjsj;
    		
    		document.all.ksfzrp_combo.disabled=true;
    		document.all.ksfzrtjsjp.disabled=true;
    		odin.setComboReadOnly("ksfzrp");
    		document.all.dwldyj_p.disabled=true;
    		document.all.dwldp_combo.disabled=true;
    		odin.setComboReadOnly("dwldp");
    		document.all.dwldtjsj_p.disabled=true;
    		document.all.xgsm_p.disabled=true;
    		document.all.mkxgr_p.disabled=true;
    		document.all.mkxgrtjsj_p.disabled=true;
    		document.all.xxrycsyj_p.disabled=true;
    		document.all.xxcsr_p.disabled=true;
    		document.all.xxcsrtjsj_p.disabled=true;
    	}else{
    		document.getElementById("p2").style.display="none"; 
    		document.getElementById("p3").style.display="none"; 
    		document.getElementById("p4").style.display="none"; 
    		document.getElementById("p5").style.display="none";
    		document.getElementById("p6").style.display="none";
    		
    		odin.setSelectValue("ksfzrp",response.data.ksfzr);
    		document.all.ksfzrtjsjp.value=response.data.ksfzrtjsj;
    		document.all.dwldyj_p.value=response.data.dwldyj;
    		odin.setSelectValue("dwldp",response.data.dwld);
    		document.all.dwldtjsj_p.value=response.data.dwldtjsj;
    		document.all.xgsm_p.value=response.data.xgsm;
    		document.all.mkxgr_p.value=response.data.mkxgr;
    		document.all.mkxgrtjsj_p.value=response.data.mkxgrtjsj;
    		document.all.xxrycsyj_p.value=response.data.xxrycsyj;
    		document.all.xxcsr_p.value=response.data.xxcsr;
    		document.all.xxcsrtjsj_p.value=response.data.xxcsrtjsj;
    		
    		document.all.ksfzrp_combo.disabled=true;
    		document.all.ksfzrtjsjp.disabled=true;
    		odin.setComboReadOnly("ksfzrp");
    		document.all.dwldyj_p.disabled=true;
    		document.all.dwldp_combo.disabled=true;
    		odin.setComboReadOnly("dwldp");
    		document.all.dwldtjsj_p.disabled=true;
    		document.all.xgsm_p.disabled=true;
    		document.all.mkxgr_p.disabled=true;
    		document.all.mkxgrtjsj_p.disabled=true;
    		document.all.xxrycsyj_p.disabled=true;
    		document.all.xxcsr_p.disabled=true;
    		document.all.xxcsrtjsj_p.disabled=true;
    		
    	}
    	
    }
    
    ///////////////////科室审核/////////////////////////
    function refer_p2(){
    	var dto ={};
        dto.billstyle=document.all.billstyle.value;//单子类型 
    	var xgxz='';
    	if(document.all.old_p.checked==true&&xgxz==''){
    		xgxz='old;'
    	}
    	if(document.all.medica_p.checked==true){
    		xgxz=xgxz+'medica;'
    	}
    	if(document.all.injury_p.checked==true){
    		xgxz=xgxz+'injury;'
    	}
    	if(document.all.unemploy_p.checked==true){
    		xgxz=xgxz+'unemploy;'
    	}
    	if(document.all.procreate_p.checked==true){
    		xgxz=xgxz+'procreate;'
    	}
    	if(document.all.landless_p.checked==true){
    		xgxz=xgxz+'landless;'
    	}
    	if(document.all.town_p.checked==true){
    		xgxz=xgxz+'town;'
    	}
    	if(document.all.landtrade_p.checked==true){
    		xgxz=xgxz+'landtrade'
    	}   
	    dto.xgxz=xgxz;
	    var xglx='';
	    if(document.all.xmxg_p.checked==true){
	    	xglx='xmxg;';
	    }
	    if(document.all.sfzxg_p.checked==true){
	    	xglx=xglx+'sfzxg;';
	    }
	    if(document.all.cjgzrqxg_p.checked==true){
	    	xglx=xglx+'cjgzrqxg;';
	    }
	    if(document.all.gryssjhx_p.checked==true){
	    	xglx=xglx+'gryssjhx;';
	    }	
	    if(document.all.qt_p.checked==true){
	    	xglx=xglx+'qt';
	    }	
	    dto.xglx=xglx;	
	    dto.ywks=document.all.ywksp.value;
	    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`
	    //修改前数据
	    dto.sch=document.all.sch_p.value; //手册号
	    dto.xm=document.all.xm_p.value;	//姓名
	    dto.sfz=document.all.sfz_p.value;	//身份证
	    dto.cjgzsj=document.all.cjgzsj_p.value;	//参加工作日期
	    dto.xgyy=document.all.xgyy_p.value;	//修改原因
	    dto.clqd=document.all.clqd_p.value;		//材料清单
	    
	    //修改后数据
	    dto.xmxgh=document.all.xmxgh_p.value;	//姓名修改后
	    dto.sfzxgh=document.all.sfzxgh_p.value;	//身份证修改后
	    dto.cjgzsjxgh=document.all.cjgzsjxgh_p.value;	//参加工作时间修改后
	    
	    dto.kstjr=document.all.kstjrp.value;		//提交人
	    dto.kstjsj=document.all.kstjsj_p.value;	//提交时间
	    dto.ksfzr=document.all.ksfzrp.value;	//科室负责人
	    dto.ksfzrtjsj=document.all.ksfzrtjsjp.value;	//科室负责人提交时间
	    dto.moduleid = document.all.moduleid.value;
	    
	    //输入控制
	    if(dto.sch==""){
	    	alert("手册号不能为空！");
	    }else if(dto.xgyy==""){
	    	alert("修改原因不能为空");
	    }else if(dto.kstjr==""){
	    	alert("提交人不能为空");
	    }else if(dto.kstjsj==""){
	    	alert("提交时间不能为空");
	    }else if(dto.ksfzr==""){
	    	alert("科室负责人不能为空");
	    }else if(dto.ksfzrtjsj==""){
	    	alert("科室负责人提交时间不能为空");
	    }else{
	    	personUpdate(dto,refer_p2Success,failfun,true,true)
	    }
    }
    
    ////////////////////科室负责人修改////////////////////
    function edit_p2(){
    	var edit=document.all.dw_edit.checked;
    	if(edit){
    		odin.setComboReadOnly("ywksp",false);
    		document.all.old_p.disabled=false;
    		document.all.medica_p.disabled=false;
    		document.all.injury_p.disabled=false;
    		document.all.unemploy_p.disabled=false;
    		document.all.procreate_p.disabled=false;
    		document.all.landless_p.disabled=false;
    		document.all.town_p.disabled=false;
    		document.all.landtrade_p.disabled=false;
    		document.all.xmxg_p.disabled=false;
    		document.all.sfzxg_p.disabled=false;
    		document.all.cjgzrqxg_p.disabled=false;
    		document.all.gryssjhx_p.disabled=false;
    		document.all.qt_p.disabled=false;
    		document.all.sch_p.disabled=false;
    		document.all.xgyy_p.disabled=false;
    		document.all.clqd_p.disabled=false;
    		document.all.xmxgh_p.disabled=false;
    		document.all.sfzxgh_p.disabled=false;
    		document.all.cjgzsjxgh_p.disabled=false;
    		document.all.kstjrp_combo.disabled=false;
    		document.all.kstjsj_p.disabled=false;
    	}else{
    		odin.setComboReadOnly("ywksp");
    		document.all.old_p.disabled=true;
    		document.all.medica_p.disabled=true;
    		document.all.injury_p.disabled=true;
    		document.all.unemploy_p.disabled=true;
    		document.all.procreate_p.disabled=true;
    		document.all.landless_p.disabled=true;
    		document.all.town_p.disabled=true;
    		document.all.landtrade_p.disabled=true;
    		document.all.xmxg_p.disabled=true;
    		document.all.sfzxg_p.disabled=true;
    		document.all.cjgzrqxg_p.disabled=true;
    		document.all.gryssjhx_p.disabled=true;
    		document.all.qt_p.disabled=true;
    		document.all.sch_p.disabled=true;
    		document.all.xgyy_p.disabled=true;
    		document.all.clqd_p.disabled=true;
    		document.all.xmxgh_p.disabled=true;
    		document.all.sfzxgh_p.disabled=true;
    		document.all.cjgzsjxgh_p.disabled=true;
    		document.all.kstjrp_combo.disabled=true;
    		document.all.kstjsj_p.disabled=true;
    		
    	}
    }	
    
    
     ///////////////////领导审核/////////////////////////
    function refer_p4(){
    	var dto={};
    	dto.dwldyj=document.all.dwldyj_p.value;
    	dto.dwld=document.all.dwldp.value;
    	dto.dwldtjsj=document.all.dwldtjsj_p.value;
    	dto.moduleid = document.all.moduleid.value;
    	if(dto.dwldyj==""){
    		alert("领导意见不能为空");
    	}else if(dto.dwld==""){
    		alert("领导不能为空");
    	}else if(dto.dwldtjsj==""){
    		alert("提交时间不能为空");
    	}else {
    		personGuidanceAuditing(dto,refer_p4Success,failfun,true,true)
    	}
    }
    
    
     ///////////////////领导复核/////////////////////////
    function refer_p5(){
    	var dto = {};
    	dto.xgsm = document.all.xgsm_p.value;
    	dto.mkxgr = document.all.mkxgr_p.value;
    	dto.mkxgrtjsj= document.all.mkxgrtjsj_p.value;
    	dto.moduleid = document.all.moduleid.value;
    	if(dto.xgsm==""){
    		alert("意见不能为空");
    	}else if(dto.mkxgr==""){
    		alert("人员不能为空");
    	}else if(dto.mkxgrtjsj==""){
    		alert("提交时间不能为空");
    	}else {
    		reguidanceAuditing(dto,refer_p4Success,failfun,true,true);
    	}
    }
    
     ///////////////////信息人员测试/////////////////////////
    function refer_p6(){
    	var dto = {};
    	dto.xxrycsyj = document.all.xxrycsyj_p.value;
    	dto.xxcsr = document.all.xxcsr_p.value;
    	dto.xxcsrtjsj = document.all.xxcsrtjsj_p.value;
    	dto.moduleid = document.all.moduleid.value;
    	if(dto.xxrycsyj==""){
    		alert("意见不能为空");
    	}else if(dto.xxcsr==""){
    		alert("人员不能为空");
    	}else if(dto.xxcsrtjsj==""){
    		alert("提交时间不能为空");
    	}else {
    		confirm(dto,refer_p4Success,failfun,true,true);
    	}
    }
    
    function refer_p2Success(){
    	odin.alert("修改成功",clear);
    }
    
   	function refer_p4Success(){
   		odin.alert("审核成功",clear);
   	}
   	
   	function clear_dwldyj_p(){
   		document.all.dwldyj_p.value=''; 
   	}
   	
   	function clear_xxrycsyj_p(){
   		document.all.xxrycsyj_p.value='';
   	}
   	function clear_xgsm_p(){
   		document.all.xgsm_p.value=''; 
   	}
   	
   	function clear(){
   		odin.reset();
   	}
   	
   	function checkIdCard(){
   		var id = document.all.sfzxgh_p.value;
   		if(id.match(/^\d{17}(\d|x|X)$/)){
   			
   		}else if(id.match(/^\d{15}$/)){
   		}else {
   			alert("身份证号码不正确");
   			document.all.sfzxgh_p.value='';
   		}
   	}
   	
    function drop_p(){
    	
    	if(document.all.drop_person.checked==true){		
    	   odin.confirm("是否要撤销此单子？",doOtherp2);
    	}else{
    	   odin.confirm("是否要恢复此单子？",doOtherp3);

    	} 	
    }
    
    function doOtherp2(btn){	
    	if(btn=='ok'){
    	   var dto ={};  
	       dto.billflag='6';
	       dto.moduleid=document.all.moduleid.value;
           personStateControl(dto,billStateControlSuccess1,failfun,true,true);     		
    	}else{
    		odin.reset();
    	}
    }
    
    function doOtherp3(btn){
    	if(btn=='ok'){
    	   var dto ={}; 
    	   dto.billflag='';
    	   dto.moduleid=document.all.moduleid.value;
    	   personStateControl(dto,billStateControlSuccess2,failfun,true,true);   		
    	}else{
    		odin.reset();
    	}   	
    }

