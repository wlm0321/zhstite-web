/*
 * 失业缴费记录补登
 * 郭文峰
 */
function retrieveInfo(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001;
	retrivePersonInfo(aac001,retrivePersonInfoSucc,doFail);
}
function retrivePersonInfoSucc(response){
	if(!(response.data ==null || response.data == "")){
		document.all.eab001.value=response.data;
   		eab001Change();
	}
   	document.all.aae180.value=0;
	document.all.aae020.value=0;
	document.all.aae022.value=0;
}
/*
增加记录
*/
function addRecord() 
{
	var aac001=document.all.aac001.value;
	if(aac001 != null && aac001 != ""){
		var eac003=0;
		if(document.all.aae003.value==null || document.all.aae003.value =="" || document.all.aae002.value==null || document.all.aae002.value==""){
			alert("起止年月不能为空");
			return;
		}else{
			if(document.all.aae003.value>document.all.aae002.value)
			{
				alert("截至年月不能小于开始年月");
				return;
			}else{
				if(document.all.aae003.value<199901 || document.all.aae002.value>200806){
					alert("开始年月不能小于199901，截至年月不能大于200806");
					return;
				}
				var year1=parseInt(new String(document.all.aae002.value).substr(0,4));
				var month1=Number(new String(document.all.aae002.value).substr(4,2));
				var year2=parseInt(new String(document.all.aae003.value).substr(0,4));
				var month2=Number(new String(document.all.aae003.value).substr(4,2));
				var yearNum=0;
				var monthNum=0;
				if(month1<month2){
					year1=year1-1;
					yearNum=(year1-year2)*12;					
					monthNum=month1-month2+13;
				}else{
					yearNum=(year1-year2)*12;
					monthNum=month1-month2+1;					
				}
				eac003=yearNum+monthNum;
			}
		}
		odin.addGridRowData('gridItem',{aae003:document.all.aae003.value,aae002:document.all.aae002.value,eac003:eac003});
		
	}
}
/*
减少记录,选中一条删除一条
*/
function reduceRecord() 
{
	var aac001=document.all.aac001.value; 
	if(aac001 != null && aac001 != ""){
		var grid=Ext.getCmp('gridItem');
		var records=grid.getSelectionModel().getSelections()[0];
		grid.store.remove(records); 
		//var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
		//alert("go");
		//var records=odin.ext.getCmp('gridItem').store.remove(odin.ext.getCmp('gridItem').store.getAt(0));		

		/*var count = records.length;
		for(var i=0;i<count;i++){
			grid.remove(records[i]);
		}*/
	}
}
function save()
{
	var data=odin.getGridJsonData("gridItem");
 	odin.submit(document.BenefitAddRecordsForm,doSuccess,doFail);
}
function doSuccess()
{
	alert("保存成功");
	odin.reset();
}
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
} 
function query(){}
function clear(){}
function compute(){}

