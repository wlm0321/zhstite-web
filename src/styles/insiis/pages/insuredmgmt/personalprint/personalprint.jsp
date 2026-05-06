<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>已结算费用查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="personalprint.js"></script>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<table width="98%" >
<tr>
  <td><odin:groupBox title="输入查询条件">
				<table border="0" id="table1" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:numberEdit property="aic008" label="退回领取养老保险金额" size="40" value="0" />
						<odin:numberEdit property="aic009" label="扣抵各类养老保障转入额" size="40" value="0" />
					</tr>	
					<tr>	
							<tr>
								<td colspan="6" align="center"><odin:button
									text="打印" handler="print"  /></td>
							</tr>

	</table>
	</odin:groupBox>
    </td>
</tr>	
</table>

  
  
  

</odin:base>

</body>
</html>
<tags:SysParam/>

