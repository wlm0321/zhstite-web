<%@ tag pageEncoding="GBK" body-content="empty" small-icon="" display-name="医保基本信息查询" description="基本信息查询" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ attribute name="onPersonSelected" description="当人员被选择时调用" required="true"%>
<%@ attribute name="onPersonCleared" description="当人员被清除时调用" required="false"%>

<script language="JavaScript">
	var personData;
	function personSelected(psdata){
		personData=psdata;
		odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/RetrieveMedInfoAction.do?method=retrieveMedInfo",
							{'aac001':psdata.aac001,'eae020':psdata.eae020,'aae031':psdata.aae031},retrieveMedInfoSuccess,failreturn);		
	}
	function retrieveMedInfoSuccess(response){	
		if(!(personData.aae031 >0)){
			<%=onPersonSelected%>(personData,response.data);
		}
		document.all.akc021.value=response.data.akc021_key;
		document.all.eae020.value=response.data.eae020;
		if(response.data.akc021_key=='31'){//离休
			var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl1.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}else if(response.data.eae020=='27'){//老办法
		    var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl3.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
		else if(response.data.eae020=='29'){//单统
		    var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl2.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
		else if(response.data.eae020=='25'){//合作医疗
		    var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl4.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
		else{//统账
			var panel = Ext.getCmp('medInfoPanel');
			medInfoTpl.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
	}	
	function failreturn(response){	
   		odin.showErrorMessage(response);
	}
	
	/////////////////跳转界面///////////////////////////////////////
	///异地安置
	function loadYdazPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="22ffec2727cac5cf3049eb190dc9415f";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("22ffec2727cac5cf3049eb190dc9415f","/pages/medicalmgmt/patientrelocatedreg/OpenPatientRelocatedRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	  //转院住院
	function loadZwzyPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="302f92c61aeac1f4465d57a77105336e";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	 
	    odin.loadPageInTab("302f92c61aeac1f4465d57a77105336e","/pages/medicalmgmt/egresshospitalize/OpenEgressHospitalizeForQueryAction.do?aac001="+aac001+"",false,"");
	}
	//规定病
	function loadJbtsbPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="7085532094968E01409D761987E5B554";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);} 
	  
	    odin.loadPageInTab("7085532094968E01409D761987E5B554","/pages/medicalmgmt/especialdiseasereg/OpenEspecialDiseaseRegForQueryAction.do?aac001="+aac001+"",false,"");
	}

   //暂居外地
	function loadZjwdPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="692d79a2f12090be3dbc2f65709908b3";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	  
	    odin.loadPageInTab("692d79a2f12090be3dbc2f65709908b3","/pages/medicalmgmt/patientrelocatedreg/OpenTempTenantReg2Action.do?aac001="+aac001+"",false,"");
	}
	
	 
	//转诊登记
	function loadZzdjPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="302f92c61aeac1f4465d57a77105336e";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	  
	    odin.loadPageInTab("302f92c61aeac1f4465d57a77105336e","/pages/medicalmgmt/egresshospitalize/OpenEgressHospitalizeForQueryAction.do?aac001="+aac001+"",false,"");
	}
	
	 //家庭病床登记
	function loadJtbcPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="368d10a4626cbe5b13ef01e7cafa0ccd";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	  
	    odin.loadPageInTab("368d10a4626cbe5b13ef01e7cafa0ccd","/pages/medicalmgmt/familybedreg/OpenFamilyBedRegQueryAction.do?aac001="+aac001+"",false,"");
	}
	//特药特治特检登记
	function loadTytjPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="3b36c97642ae22c36e8dc254bd919dcb";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	  
	    odin.loadPageInTab("3b36c97642ae22c36e8dc254bd919dcb","/pages/medicalmgmt/especiallistreg/OpenEspecialListRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	//暂居外地（老办法）
	function loadTqccPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="4b9654e8d2ed40eb30be6d93be115cdc";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	 
	    odin.loadPageInTab("4b9654e8d2ed40eb30be6d93be115cdc","/pages/medicalmgmt/patientrelocatedreg/OpenEgressRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	
	//2012新增 （居住地登记互认 登记）
	function loadJzddjhrPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="C92A139B425D263668231AA5360A3651";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}	 
	    odin.loadPageInTab("C92A139B425D263668231AA5360A3651","/pages/medicalmgmt/patientrelocatedreg/OpenTempTenantRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	
	//2012新增 报销业务受理登记
	function loadBxywslPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="5cab947dd1a157a67b1d08b9a8667cd4";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}	 
	    odin.loadPageInTab("5cab947dd1a157a67b1d08b9a8667cd4","/pages/medicalmgmt/reimburseexpense/OpenCardReadAcceptAction.do?aac001="+aac001+"",false,"");
	}
	//2013新增 关联"人员联系信息"模块
	function loadRylxxxPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="7c793e6ff0b914cc112b8a249d7590d2";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}	 
	    odin.loadPageInTab("7c793e6ff0b914cc112b8a249d7590d2","/pages/medicalmgmt/personconinfo/OpenpersonconinfoAction.do?aac001="+aac001+"",false,"");
	}
	//市外转院登记
	function loadSwzwdjPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="7ef4120b7c8929c14173b567fdff4cc1";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("7ef4120b7c8929c14173b567fdff4cc1","/pages/medicalmgmt/egresshospitalcrossprovince/OpenEgressHospitalCrossProvinceAction.do?aac001="+aac001+"",false,"");
	}
	//慢性病备案
	function loadmxbdjPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="19E2D788DCFB46D35545D9036CC311AD";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("19E2D788DCFB46D35545D9036CC311AD","/pages/medicalmgmt/chronicdiseasereg/OpenChronicDiseaseQueryAction.do?aac001="+aac001+"",false,"");
	}
		
<odin:template name="medInfoTpl">
	'<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
	'<div><p><span class="psinfo_data">累计信息:&nbsp;累计列入统筹基数&nbsp;<span id="ekc099">{ekc099}</span>,&nbsp;住院次数&nbsp;<span id="akc200">{akc200}</span>,&nbsp;门诊起付累计&nbsp;<span id="ekc105">{ekc105}</span>,&nbsp;门诊统筹进入额度&nbsp;<span id="ekb011">{ekb011}</span>,&nbsp;慢性病门诊统筹基金进入额度&nbsp;<span id="ekb017">{ekb017}</span>,&nbsp;门诊统筹剩余额度&nbsp;<span id="mztcsyed">{mztcsyed}</span>,&nbsp;慢性病门诊剩余额度&nbsp;<span id="mxbtcsyed">{mxbtcsyed}</span>,&nbsp;门诊诊查费统筹支出累计&nbsp;<span id="ekb012">{ekb012}</span>,&nbsp;门诊民政救助金额&nbsp;<span id="ekb007">{ekb007}</span>,&nbsp;累计民政救助金额&nbsp;<span id="ljmzjz">{ljmzjz}</span>,&nbsp;个人账户余额&nbsp;<span id="zzh">{zongzhanghu}</span>,&nbsp;当年账户余额&nbsp;<span id="ekb030">{ekb030}</span>,&nbsp;历年账户余额&nbsp;<span id="ekb031">{ekb031}</span>,&nbsp;列入大病保险基数&nbsp;<span id="lrdbbxjshj">{lrdbbxjshj}</span>,&nbsp;普通列入大病保险基数&nbsp;<span id="ekc017">{ekc017}</span>,&nbsp;备案列入大病保险基数&nbsp;<span id="ekc041">{ekc041}</span>,&nbsp;</span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_data">登记信息:</span>',
	'<span class="psinfo_data">',
			
	'<a href=javascript:loadRylxxxPage("{personData.aac001}");><span id="t_aac001">人员联系信息</span></a> ',
	
	'<tpl for="dtolst">',
	'<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst1">',
	'<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst2">',
	'<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst3">',
	'<a href=javascript:loadZjwdPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst4">',
	'<a href=javascript:loadZzdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst5">',
	'<a href=javascript:loadJtbcPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst6">',
	'<a href=javascript:loadTytjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst7">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst8">',
	'<a href=javascript:loadJzddjhrPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	
	'<tpl for="dtolst9">',
	'<a href=javascript:loadBxywslPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst10">',
	'<a href=javascript:loadSwzwdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst11">',
	'<a href=javascript:loadmxbdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'</span>',
	
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">人员限制类型:&nbsp;<span id="t_eaz025">{eaz025}</span>',
	'</div>'
	
</odin:template>


<odin:template name="medInfoTpl1">
	'<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
	'<div><p><span class="psinfo_data">累计信息:&nbsp;需冲抵包干费&nbsp;<span id="ekc096">{ekc096}</span>,&nbsp;住院次数&nbsp;<span id="akc200">{akc200}</span>,&nbsp;累计离休基金支出&nbsp;<span id="ekb003">{ekb003}</span>,&nbsp;门诊统筹进入额度&nbsp;<span id="ekb011">{ekb011}</span>,&nbsp;个人账户余额&nbsp;<span id="zzh">{zongzhanghu}</span>,&nbsp;当年个帐余额&nbsp;<span id="ekb030">{ekb030}</span>,&nbsp;历年个帐余额&nbsp;<span id="ekb031">{ekb031}</span>,&nbsp;门诊诊查费统筹支出累计&nbsp;<span id="ekb012">{ekb012}</span>,&nbsp;列入大病保险基数&nbsp;<span id="lrdbbxjshj">{lrdbbxjshj}</span>,&nbsp;普通列入大病保险基数&nbsp;<span id="ekc017">{ekc017}</span>,&nbsp;备案列入大病保险基数&nbsp;<span id="ekc041">{ekc041}</span>,&nbsp;</span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_data">登记信息:</span>',
	'<span class="psinfo_data">',
			
	'<a href=javascript:loadRylxxxPage("{personData.aac001}");><span id="t_aac001">人员联系信息</span></a> ',
	
	'<tpl for="dtolst">',
	'<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst1">',
	'<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst2">',
	'<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst3">',
	'<a href=javascript:loadZjwdPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst4">',
	'<a href=javascript:loadZzdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst5">',
	'<a href=javascript:loadJtbcPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst6">',
	'<a href=javascript:loadTytjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst7">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst8">',
	'<a href=javascript:loadJzddjhrPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst9">',
	'<a href=javascript:loadBxywslPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst10">',
	'<a href=javascript:loadSwzwdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">人员限制类型:&nbsp;<span id="t_eaz025">{eaz025}</span>',
	'</div>'
	
</odin:template>

<odin:template name="medInfoTpl2">
	'<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
	'<div><p><span class="psinfo_data">累计信息:&nbsp;累计列入统筹基数&nbsp;<span id="ekc099">{ekc099}</span>,&nbsp;住院次数&nbsp;<span id="akc200">{akc200}</span>,&nbsp;门诊起付累计&nbsp;<span id="ekc105">{ekc105}</span>,&nbsp;门诊统筹进入额度&nbsp;<span id="ekb011">{ekb011}</span>,&nbsp;个人账户余额&nbsp;<span id="zzh">{zongzhanghu}</span>,&nbsp;当年个帐余额&nbsp;<span id="ekb030">{ekb030}</span>,&nbsp;历年个帐余额&nbsp;<span id="ekb031">{ekb031}</span>,&nbsp;门诊诊查费统筹支出累计&nbsp;<span id="ekb012">{ekb012}</span>,&nbsp;列入大病保险基数&nbsp;<span id="lrdbbxjshj">{lrdbbxjshj}</span>,&nbsp;普通列入大病保险基数&nbsp;<span id="ekc017">{ekc017}</span>,&nbsp;备案列入大病保险基数&nbsp;<span id="ekc041">{ekc041}</span>,&nbsp;</span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_data">登记信息:</span>',
	'<span class="psinfo_data">',
			
	'<a href=javascript:loadRylxxxPage("{personData.aac001}");><span id="t_aac001">人员联系信息</span></a> ',
	
	'<tpl for="dtolst">',
	'<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst1">',
	'<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst2">',
	'<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst3">',
	'<a href=javascript:loadZjwdPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst4">',
	'<a href=javascript:loadZzdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst5">',
	'<a href=javascript:loadJtbcPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst6">',
	'<a href=javascript:loadTytjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst7">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst8">',
	'<a href=javascript:loadJzddjhrPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst9">',
	'<a href=javascript:loadBxywslPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst10">',
	'<a href=javascript:loadSwzwdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">人员限制类型:&nbsp;<span id="t_eaz025">{eaz025}</span>',
	'</div>'
	
</odin:template>
//老办法
<odin:template name="medInfoTpl3">
	'<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
	'<div><p><span class="psinfo_data">累计信息:&nbsp;累计列入统筹基数&nbsp;<span id="ekc099">{ekc099}</span>,&nbsp;需冲抵包干费&nbsp;<span id="ekc096">{ekc096}</span>&nbsp;,住院次数&nbsp;<span id="akc200">{akc200}</span>,&nbsp;门诊统筹进入额度&nbsp;<span id="ekb011">{ekb011}</span>,&nbsp;当年个帐余额&nbsp;<span id="ekb030">{ekb030}</span>,&nbsp;历年个帐余额&nbsp;<span id="ekb031">{ekb031}</span>,&nbsp;门诊诊查费统筹支出累计&nbsp;<span id="ekb012">{ekb012}</span>,&nbsp;列入大病保险基数&nbsp;<span id="lrdbbxjshj">{lrdbbxjshj}</span>,&nbsp;普通列入大病保险基数&nbsp;<span id="ekc017">{ekc017}</span>,&nbsp;备案列入大病保险基数&nbsp;<span id="ekc041">{ekc041}</span>,&nbsp;</span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_data">登记信息:</span>',
	'<span class="psinfo_data">',
			
	'<a href=javascript:loadRylxxxPage("{personData.aac001}");><span id="t_aac001">人员联系信息</span></a> ',
	
	'<tpl for="dtolst">',
	'<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst1">',
	'<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst2">',
	'<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst3">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}(老办法)</span></a> ',
	'</tpl>',
	'<tpl for="dtolst4">',
	'<a href=javascript:loadZzdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst5">',
	'<a href=javascript:loadJtbcPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst6">',
	'<a href=javascript:loadTytjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst7">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst8">',
	'<a href=javascript:loadJzddjhrPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst9">',
	'<a href=javascript:loadBxywslPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'<tpl for="dtolst10">',
	'<a href=javascript:loadSwzwdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	
	'</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">人员限制类型:&nbsp;<span id="t_eaz025">{eaz025}</span>',
	'</div>'
</odin:template>

//合作医疗
<odin:template name="medInfoTpl4">
  '<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
  '<div><p><span class="psinfo_data">累计信息:&nbsp;居民医保住院列入统筹基数&nbsp;<span id="ekc099">{ekc099}</span>,&nbsp;居民医保住院次数&nbsp;<span id="akc200">{akc200}</span>,&nbsp;居民医保住院已支付额&nbsp;<span id="zytcljzf">{zytcljzf}</span>,&nbsp;居民医保门诊已支付额&nbsp;<span id="ekc107">{ekc107}</span>,&nbsp;慢性病门诊统筹累计支付&nbsp;<span id="ekc109">{ekc109}</span>,&nbsp;门诊统筹剩余额度&nbsp;<span id="jmmztcsyxe">{jmmztcsyxe}</span>,&nbsp;慢性病门诊剩余额度&nbsp;<span id="jmmxbtcsyxe">{jmmxbtcsyxe}</span>,&nbsp;居民医保门诊规定病基数&nbsp;<span id="ekc103">{ekc103}</span>,&nbsp;居民医保列入大病保险基数&nbsp;<span id="ekc017">{ekc017}</span>,&nbsp;居民医保门诊诊查费统筹支出累计&nbsp;<span id="ekb012">{ekb012}</span>,&nbsp;门诊民政救助金额&nbsp;<span id="ekb007">{ekb007}</span>,&nbsp;累计民政救助金额&nbsp;<span id="ljmzjz">{ljmzjz}</span>,&nbsp;个人账户余额&nbsp;<span id="zzh">{zongzhanghu}</span>,&nbsp;当年个帐余额&nbsp;<span id="ekb030">{ekb030}</span>,&nbsp;历年个帐余额&nbsp;<span id="ekb031">{ekb031}</span>,&nbsp;列入大病保险基数&nbsp;<span id="lrdbbxjshj">{lrdbbxjshj}</span>,&nbsp;普通列入大病保险基数&nbsp;<span id="ekc017">{ekc017}</span>,&nbsp;备案列入大病保险基数&nbsp;<span id="ekc041">{ekc041}</span>,&nbsp;</span>',
  '</span></div>',
  '<div style="margin-top:3px">',
  '<span class="psinfo_data">登记信息:</span>',
  '<span class="psinfo_data">',
      
  '<a href=javascript:loadRylxxxPage("{personData.aac001}");><span id="t_aac001">人员联系信息</span></a> ',
  
  '<tpl for="dtolst">',
  '<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  '<tpl for="dtolst1">',
  '<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  '<tpl for="dtolst2">',
  '<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  '<tpl for="dtolst3">',
  '<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}(老办法)</span></a> ',
  '</tpl>',
  '<tpl for="dtolst4">',
  '<a href=javascript:loadZzdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  '<tpl for="dtolst5">',
  '<a href=javascript:loadJtbcPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  '<tpl for="dtolst6">',
  '<a href=javascript:loadTytjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  '<tpl for="dtolst7">',
  '<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  
  '<tpl for="dtolst8">',
  '<a href=javascript:loadJzddjhrPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  
  '<tpl for="dtolst9">',
  '<a href=javascript:loadBxywslPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  
  '<tpl for="dtolst10">',
  '<a href=javascript:loadSwzwdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  
  '<tpl for="dtolst11">',
  '<a href=javascript:loadmxbdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
  '</tpl>',
  
  '</span>',
  '</div>',
  '<div style="margin-top:3px">',
  '<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
  '</div>',
  '<div style="margin-top:3px">',
  '<div><p><span class="psinfo_data">人员限制类型:&nbsp;<span id="t_eaz025">{eaz025}</span>',
  '</div>'
</odin:template>

function medInfoTplCollapse(){
	Ext.getCmp('medInfoPanel').collapse(true);
	//Ext.getCmp('medInfoPanel1').collapse(true);
}

function personCleared(){
	medInfoTplCollapse();
	<%=onPersonCleared%>();
}
</script>

<tags:BasicEmpInfo onPersonCleared="personCleared" onPersonSelected="personSelected" beforeDetailsCollapse="medInfoTplCollapse"/>
<odin:panel property="medInfoPanel" frame="false" collapsed="true"  collapsible="true" contentEl=""/>


