<%@ tag pageEncoding="GBK" body-content="empty" small-icon="" display-name="医保基本信息查询" description="基本信息查询" %>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ attribute name="onPersonSelected" description="当人员被选择时调用" required="true"%>
<%@ attribute name="onPersonCleared" description="当人员被清除时调用" required="false"%>

<script language="JavaScript">
	var personData;
	function personSelected(psdata){
		personData=psdata;
		odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/RetrieveMedInfoAction.do?method=retrieveMedInfo",
							{'aac001':psdata.aac001,'cnbflag':'1'},retrieveMedInfoSuccess,null);		
	}
	function retrieveMedInfoSuccess(response){			
		<%=onPersonSelected%>(personData,response.data);
		document.all.akc021.value=response.data.akc021_key;
		if(response.data.akc021_key=='31'||response.data.akc021_key=='32'||response.data.akc021_key=='34'||response.data.akc021_key=='35'||response.data.akc021_key=='36'){		
			var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl1.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}else{
			var panel = Ext.getCmp('medInfoPanel');
			medInfoTpl.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
	}	
	
	/////////////////跳转界面///////////////////////////////////////
	function loadJbtsbPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="7085532094968E01409D761987E5B554";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("7085532094968E01409D761987E5B554","/pages/medicalmgmt/especialdiseasereg/OpenEspecialDiseaseRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	function loadBctsbPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="6C9F3BC8F7DFD199DF8FE27DDDC4F3D3";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("6C9F3BC8F7DFD199DF8FE27DDDC4F3D3","/pages/medicalmgmt/allowancediseasereg/OpenAllowanceDiseaseRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	function loadYdazPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="22ffec2727cac5cf3049eb190dc9415f";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("22ffec2727cac5cf3049eb190dc9415f","/pages/medicalmgmt/patientrelocatedreg/OpenPatientRelocatedRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	function loadZwzyPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="302f92c61aeac1f4465d57a77105336e";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("302f92c61aeac1f4465d57a77105336e","/pages/medicalmgmt/egresshospitalize/OpenEgressHospitalizeForQueryAction.do?aac001="+aac001+"",false,"");
	}
	function loadHrdjPage(aac001){ //居住地互认地区登记
	    var tabs=top.main.tabs;
	    var aid="C92A139B425D263668231AA5360A3651";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("C92A139B425D263668231AA5360A3651","/pages/medicalmgmt/patientrelocatedreg/OpenTempTenantRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
	
	function loadTqccPage(aac001){
	    var tabs=top.main.tabs;
	    var aid="4b9654e8d2ed40eb30be6d93be115cdc";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	    odin.loadPageInTab("4b9654e8d2ed40eb30be6d93be115cdc","/pages/medicalmgmt/egressreg/OpenEgressRegForQueryAction.do?aac001="+aac001+"",false,"");
	}
		
<odin:template name="medInfoTpl">
	'<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
	'<div><p><span class="psinfo_data">累计信息:&nbsp;统筹支付&nbsp;<span id="t_ake053">{ake053_t}</span>,&nbsp;大额支付&nbsp;<span id="d_ake053">{ake053_d}</span>,&nbsp;补助支付&nbsp;<span id="bzlj_ake053">{ake053_bzlj}</span>,&nbsp;财政列支&nbsp;<span id="zxjj_ake053">{ake053_zxjj}</span>,&nbsp;个帐支付&nbsp;<span id="gzlj_ake053">{ake053_gzlj}</span>,&nbsp;住院次数&nbsp;<span id="z_ake053">{ake053_z}</span>,&nbsp;当年个帐余额&nbsp;<span id="d_ekc001">{ekc001}</span>,&nbsp;历年个帐余额&nbsp;<span id="akc087">{akc087}</span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_data">登记信息:</span>',
	'<span class="psinfo_data">',
	'<tpl for="dtolst">',
	'<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst2">',
	'<a href=javascript:loadBctsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst3">',
	'<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst1">',
	'<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst4">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst5">',
	'<a href=javascript:loadHrdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
	'</div>'
	
</odin:template>

<odin:template name="medInfoTpl1">
	'<div style="float:left;clear:both;margin-left:3px;margin-top:3px">',
	'<div><p><span class="psinfo_data">累计信息:&nbsp;财政列支&nbsp;<span id="zxjj_ake053">{ake053_zxjj}</span>,&nbsp;个帐支付&nbsp;<span id="gzlj_ake053">{ake053_gzlj}</span>,&nbsp;住院次数&nbsp;<span id="z_ake053">{ake053_z}</span>,&nbsp;当年个帐余额&nbsp;<span id="d_ekc001">{ekc001}</span>,&nbsp;历年个帐余额&nbsp;<span id="akc087">{akc087}</span>',
	'</span></div>',
	'<div style="margin-top:3px">',
	'<span class="psinfo_data">登记信息:</span>',
	'<span class="psinfo_data">',
	'<tpl for="dtolst">',
	'<a href=javascript:loadJbtsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst2">',
	'<a href=javascript:loadBctsbPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst3">',
	'<a href=javascript:loadYdazPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst1">',
	'<a href=javascript:loadZwzyPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst4">',
	'<a href=javascript:loadTqccPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'<tpl for="dtolst5">',
	'<a href=javascript:loadHrdjPage("{personData.aac001}");><span id="t_aka083">{aka083}</span></a> ',
	'</tpl>',
	'</span>',
	'</div>',
	'<div style="margin-top:3px">',
	'<div><p><span class="psinfo_data">医保待遇类别:&nbsp;<span id="t_akc021">{akc021}</span>',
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


