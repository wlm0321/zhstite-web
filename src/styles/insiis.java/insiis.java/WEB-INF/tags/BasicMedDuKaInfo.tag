<%@ tag pageEncoding="GBK" body-content="empty" small-icon=""
 display-name="医保读卡基本信息查询" description="读卡基本信息查询" %>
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
		if(response.data.akc021_key=='31'){		//离休
			var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl1.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}else if(response.data.eae020=='27'){
		    //老办法
		    var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl3.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
		else if(response.data.eae020=='29'){
		    //单统
		    var panel = Ext.getCmp('medInfoPanel');	
			medInfoTpl2.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
		else{
			//统账
			var panel = Ext.getCmp('medInfoPanel');
			medInfoTpl.overwrite(panel.body,response.data);
			setTimeout(function(){Ext.getCmp('medInfoPanel').expand(true);},1);
		}
	}	
	function failreturn(response){	
   	odin.showErrorMessage(response);
  //  odin.reset();
	}
	
	<odin:template name="medInfoTpl" > 	
	</odin:template>
	<odin:template name="medInfoTpl1" > 	
	</odin:template>
	<odin:template name="medInfoTpl2"> 	
	</odin:template>
	<odin:template name="medInfoTpl3" > 	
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


