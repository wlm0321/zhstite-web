
function checkAab301Succ(response)
{
	if(response.data!=""||reponse.data!=null)
	{
		odin.reSetSelectData('aab301',response.data);	
		odin.setSelectValue('aab301',response.data[0].key);
	}
}
function checkEab009Succ(response)
{
	if(response.data!=""||reponse.data!=null)
	{
		odin.reSetSelectData('eab009',response.data);	
		odin.setSelectValue('eab009',response.data[0].key);
	}
}
function checkEab030Succ(response)
{
	if(response.data!=""||reponse.data!=null)
	{
		odin.reSetSelectData('eab030',response.data);
		odin.setSelectValue('eab030',response.data[0].key);
	}
}
//地址联动
function changeEab009()
{
	var aab301=document.all.aab301.value;
	linkageArea('EAB009',aab301,getEab009Succ,null)
}
function getEab009Succ(response)
{
	odin.reSetSelectData('eab009',response.data);
	odin.setSelectValue('eab009',response.data[0].key);
	changeEab030();
}
function changeEab030()
{
	var eab009=document.all.eab009.value;
	linkageArea('EAB030',eab009,getEab030Succ,null)
}
function getEab030Succ(response)
{
	odin.reSetSelectData('eab030',response.data);
	odin.setSelectValue('eab030',response.data[0].key);
}

function search()
{
	var aab301=document.all.aab301.value;
	var eab009=document.all.eab009.value;	
	var eab030=document.all.eab030.value;
	var aac002=document.all.aac002.value;
	var hh=document.all.hh.value;
	var ryzt=document.all.ryzt.value;
	
	var sql="select a.aab301, a.eab009, a.eab030,  a.aac002, a.hh,   a.aac003, " +
			" decode(e.aae016,  '', '未登记', '0',  '登记未审核', '1',  '审核通过', '2', '审核不通过') ryzt " +
			" from dc01 a, (select a.aae016 aae016,a.aac002 aac002 from dc02 a,  (select a.aac002 aac002, max(a.aaz308) aaz308" +
			" from dc02 a, aa50 b, ae02 c where a.aaz308 = b.aaz308  and b.aaz002 = c.aaz002 and c.aaa121 = 'A40012' group by a.aac002) b " +
			" where a.aac002 = b.aac002 and a.aaz308=b.aaz308  order by a.aaz308 desc) e where a.aac002 = e.aac002(+) ";
	if(ryzt!=null&&ryzt!="")
	{
		if(ryzt=='-1')
		{
			sql="select a.aab301,a.eab009, a.eab030,a.aac002, a.hh, a.aac003,  '未登记' ryzt " +
					"from dc01 a where not exists (select 1 from dc02 b where b.aac002=a.aac002)";
		}
		else
		{
			sql+=" and e.aae016='"+ryzt+"'";
		}
		
	}
	if(aab301!=null&&aab301!="")
	{
		sql+=" and a.aab301='"+aab301+"'";
	}
	if(eab009!=null&&eab009!="")
	{
		sql+=" and a.eab009=(select aaa103 from aa10 where aaa100='EAB009' and aaa102='"+eab009+"')";
	}
	if(eab030!=null&&eab030!="")
	{
		sql+=" and a.eab030=(select aaa103 from aa10 where aaa100='EAB030' and aaa102='"+eab030+"')";
	}
	if(aac002!=null&&aac002!="")
	{
		sql+=" and a.aac002='"+aac002+"'";
	}
	if(hh!=null&&hh!="")
	{
		sql+=" and a.hh='"+hh+"'";
	}
	
	sql+=" order by to_number(a.bh1), to_number(a.bh2) ";
	//odin.alert(sql)
	var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('grid', params);
    
}

function doDbClick(grid,rowIndex,e)
{
	var gridData=Ext.getCmp("grid").store;
	var aac002 = gridData.data.itemAt(rowIndex).get('aac002');
	window.showModalDialog("register.jsp?aac002="+aac002,MDParam,"help:no;status:no;dialogWidth:52;dialogHeight:35"); 
    search();
}
function query()
{
	
}
function save()
{
	
}
function clear()
{
	
}
function compute()
{
}

