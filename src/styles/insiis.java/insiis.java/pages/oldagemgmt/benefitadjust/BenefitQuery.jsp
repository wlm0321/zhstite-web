<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇项目列表</title>
<odin:head/>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/batchadjust/loadAllBenefitItemStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table width="98%" align="center" >      
<tr>
	<td>
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
		<odin:grid property="queryList" title="待遇项目查询结果" autoFill="false" sm="row" width="500" height="290">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aaa036" />
				<odin:gridDataCol name="aaa037" />
				<odin:gridDataCol name="eae003" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>
				<odin:gridColumn  header="selectall" gridName="queryList" dataIndex="check" editor="checkbox" edited="true" width="25"/>	
				<odin:gridColumn  header="待遇项目代码" dataIndex="aaa036" editor="text" width="100"/>
				<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" editor="text" width="230"/>
				<odin:gridColumn  header="待遇类别" dataIndex="eae003" editor="select" width="90" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			 		data:[]	
				}
			</odin:gridJsonData>
		</odin:grid>
	</td>	   
</tr>	
	  
<tr>
	<td>		   
		   <table width="100%">
		   		<tr><td align="center">
					<table>
						<tr>
							<td colspan="2" >&nbsp;</td>
						</tr>
   						<tr>
    						<td width="60"><odin:button text="确 定" handler="doDbClick"/></td>
    						<td width="60"><odin:button text="取 消" handler="cancel"/></td>
  						</tr>
  					</table>
  				</td></tr>
		   </table> 
	</td>	   
</tr>

<odin:hidden property="eae003"/><!-- 待遇类别 -->
<odin:hidden property="eae060"/><!-- 调整原因 -->

</table>

<script>
	
	Ext.onReady(function(){	
		document.all.eae003.value=<%=request.getParameter("eae003")%>;
		document.all.eae060.value=<%=request.getParameter("eae060")%>;
		
		var eae003 = document.all.eae003.value;
		var eae060 = document.all.eae060.value;
		
		var dto={};
		dto.eae003 = eae003;
		
		if(eae060=='null'){
			dto.aaa157 = '1';
		}else{
			dto.aaa157 = eae060;
		}
		
		loadAllBenefitItem(dto,loadAllBenefitItemSucc,null);
		
	});
	
	function loadAllBenefitItemSucc(response){
		var benefitListStore=Ext.getCmp("queryList").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    		rs[i].check=false;
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
	}
	
	
	function doDbClick(){
		
		var benefitListStore=Ext.getCmp("queryList").store;
		var listData=new Array();
		var j=0;
		for(i=0;i<benefitListStore.data.length;i++){  
  			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				listData[j]=new Ext.data.Record({});
  				listData[j].data.aaa036=benefitListStore.data.itemAt(i).get('aaa036');
  				listData[j].data.aaa037=benefitListStore.data.itemAt(i).get('aaa037');
  				j++;
  			}
  		}	
  		
		window.returnValue=listData;
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
	
</script>

</odin:base>
</body>
</html>

