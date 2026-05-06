//ODA Generated JavaScript Stub for UnemploymentFindVS.java.Search_person
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="Search_personStub.js"></script>
function Search_person(aae002,eab036,aac001,eae007,eae008,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eab036 = eab036;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.eae008 = eae008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentfind/Search_personAction.do?method=Search_person',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

