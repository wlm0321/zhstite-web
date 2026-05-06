//ODA Generated JavaScript Stub for InsureRegVS.java.getElb002
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getElb002Stub.js"></script>
function getElb002(elb001,day,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.elb001 = elb001;
  ODA_TRANSMIT_OBJECT.day = day;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetElb002Action.do?method=getElb002',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

