<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="jgbxztb.js"></script>
<script type="text/javascript" src="getPersonRegStub.js"></script>
<script type="text/javascript" src="jgbxxStub.js"></script>
<script defer="defer" language="javascript"> 

</script>
</head>
<body>

<odin:base>  

	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />		
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:fill />	
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:fill />
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>
	
	<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
	<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/jgbxztb/SaveAction.do?method=save" method="post">
		<odin:groupBox title="机关保基数信息">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:textEdit property="aab069" label="机关单位名称" ></odin:textEdit>
	              	<odin:textEdit property="aae180" label="机关基数" ></odin:textEdit> 
	              	<odin:hidden property="s_aac001"/>
	              	<odin:hidden property="p_aac001"/>
	             </tr>
		    </table>
	 </odin:groupBox>
	 
	 <div id="ss" >  
		<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
		<odin:editgrid property="list"  width="784" height="220"  autoFill="false" title="人员参加的保险" >
		<odin:gridJsonDataModel>
		      <odin:gridDataCol name="check"/>
			  <odin:gridDataCol name="aae140" />
			  <odin:gridDataCol name="aaa027" />
			  <odin:gridDataCol name="aae030" />
			  <odin:gridDataCol name="aic001" />
			  <odin:gridDataCol name="aac033" />
			  <odin:gridDataCol name="eac070" />
			  <odin:gridDataCol name="aac008" />
			  <odin:gridDataCol name="aab050" />
			  <odin:gridDataCol name="ezd001" />
			  <odin:gridDataCol name="aaz001" />
			  <odin:gridDataCol name="aab004" />
			  <odin:gridDataCol name="aaz159" />
			  <odin:gridDataCol name="aac001" />
			  <odin:gridDataCol name="aac013" />	
			  <odin:gridDataCol name="aaz289" />  	 
			  <odin:gridDataCol name="aab033" />
			  <odin:gridDataCol name="aic020" />  	     	  	  
			  <odin:gridDataCol name="aac031" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check"  hidden="true"
		
		editor="checkbox" edited="false"/>
			  <odin:gridColumn   id="yes" header="险种类型" width="90" dataIndex="aae140"  
		
		editor="select" codeType="AAE140" edited="false"/>
			 
			  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true"
		
		edited="false"/>
			  <odin:gridColumn   header="开始日期" width="90" dataIndex="aae030" editor="date" hidden="true"
		
		format="Y-m-d" edited="false"/>
			  <odin:gridColumn   header="视同缴费月数" width="90" dataIndex="aic001"  hidden="true"
		
		edited="false" required="true"/>
			  <odin:gridColumn   header="首次参保日期" width="90" dataIndex="aac033"  hidden="true"
		
		editor="date"  format="Y-m-d" edited="false"/>
			  <odin:gridColumn   header="享受待遇状态" width="90" dataIndex="eac070"  
		
		editor="select" codeType="EAC070" edited="false"/>
			  <odin:gridColumn   header="人员参保状态" width="90" dataIndex="aac008" 
		
		editor="select" codeType="AAC008" edited="false" />
		  
			  <odin:gridColumn   header="参保日期" width="90" dataIndex="aab050" editor="date" hidden="true"
		
		edited="false" format="Y-m-d"/>
			  <odin:gridColumn   header="特殊标志" width="70" dataIndex="ezd001"  
		
		editor="select" codeType="EZD001" edited="false"/>
			  
			  <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
			  <odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="false" hidden="true"/>
			 <odin:gridColumn  	 header="人员参保关系ID" width="70" dataIndex="aaz159"  hidden="true"
		
		edited="false"/>
			   <odin:gridColumn   header="单位名称" width="120" dataIndex="aab004" edited="false" />
			  <odin:gridColumn   header="用工形式" width="70" dataIndex="aac013"  
		
		editor="select" codeType="AAC013" edited="false"/>
			  <odin:gridColumn   header="征缴规则参数类别" width="90" dataIndex="aaz289"  hidden="true"
		
		editor="select" codeType="AAZ289" edited="false"/> 
			  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="70" 
		
		editor="select" codeType="AAB033" edited="false"/>
			  <odin:gridColumn   header="缴费基数" width="70" dataIndex="aic020" edited="false"/>
			  <odin:gridColumn   header="缴费状态" width="70" dataIndex="aac031" editor="select" 
		
		codeType="AAC031" edited="false" isLast="true" />
			</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	</div>
     
	</odin:form>
	
	

</odin:base>
</body>
</html>



